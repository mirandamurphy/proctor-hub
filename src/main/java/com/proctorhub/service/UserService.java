package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.model.User;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.util.Validations;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;


/**
 * This class coordinates UserDao and UserRoleDao and holds business logic (validations)
 *
 * @author Miranda
 */

public class UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

    private final UserDao userDao;
    private final UserRoleDao userRoleDao;



    public UserService(UserDao userDao, UserRoleDao userRoleDao) {
        this.userDao = userDao;
        this.userRoleDao = userRoleDao;
    }

    private void validateRegistrationInput(String instId, String email, String firstName, String lastName, String password, String confirmPassword) {
        if (!userRoleDao.doesInstIdExist(instId)) {
            LOGGER.warn("Registration attempt with invalid inst id");
            throw new IllegalArgumentException("Institution ID is invalid");
        }

        if (!Validations.emailPatternMatches(email)) {
            LOGGER.warn("Registration attempt with invalid email format");
            throw new IllegalArgumentException("Email is invalid");
        }

        if (userDao.doesEmailExist(email)) {
            LOGGER.warn("Registration attempt with email already registered to an account");
            throw new IllegalArgumentException("Email already registered to an account");
        }

        if (Validations.isNameNullOrEmpty(firstName)) {
            LOGGER.warn("Registration attempt with empty First Name");
            throw new IllegalArgumentException("You must enter a first name");
        }

        if (Validations.isNameNullOrEmpty(lastName)) {
            LOGGER.warn("Registration attempt with empty Last Name");
            throw new IllegalArgumentException("You must enter a last name");
        }

        if (!Validations.doPasswordsMatch(password, confirmPassword)) {
            LOGGER.warn("Registration attempt with passwords that do not match");
            throw new IllegalArgumentException("Passwords do not match");
        }
    }

    public void validateEmailTokenInput(String enteredToken, String token) {
        if (!Objects.equals(enteredToken, token)) {
            LOGGER.warn("Account verification tokens do not match");
            throw new IllegalArgumentException("Incorrect code. \nPlease request a new one.");
        }
        LOGGER.info("Token entered by user matches generated token");
    }

    public boolean createUser(String email, String passwordHash, String instId, String firstName, String lastName) {
        int roleId = userRoleDao.getRoleByInstId(instId);
        User user = new User();
        user.setEmail(email);
        user.setPasswordHash(passwordHash);
        user.setInstId(instId);
        user.setRoleId(roleId);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        if (userDao.insertNewUser(user)) {
            LOGGER.info("Successfully inserted new user with inst id: {} and email: {} ", instId, email);
            return true;
        }
        LOGGER.warn("Insertion failed for user with inst id: {} and email {} ", instId, email);
        return false;
    }

    public String hashPassword(String password) {
        password = BCrypt.hashpw(password, BCrypt.gensalt());
        return password;
    }

    public void validateRegistration(String email, String password, String confirmPassword, String instId, String firstName, String lastName) {
        validateRegistrationInput(instId, email, firstName, lastName, password, confirmPassword);

    }

    public void verifyUserAccount(String instId, String enteredToken, String token) {
        validateEmailTokenInput(enteredToken, token);
        userDao.updateVerificationStatus(instId);
    }

    public User authenticateLogin(String email, String enteredPassword) {
        User user = userDao.getUserByEmail(email);

        if ((user == null) || (!validatePassword(enteredPassword, user.getPasswordHash()))){
            LOGGER.warn("Login attempt with email: {} that does not exist in system or passwords that do not match", email);
            throw new IllegalArgumentException("An incorrect email or password was entered");
        }
        if (!user.getVerifiedStatus()) {
            LOGGER.warn("Attempted login with an account that is not verified");
            throw new IllegalArgumentException("Account is not verified.\nPlease verify account by email.");
        }

        LOGGER.info("Login successful for userId={}, email={}", user.getUserId(), user.getEmail());
        return user;
    }


    public boolean validatePassword(String enteredPassword, String passwordHash) {
        if ((passwordHash == null) || !BCrypt.checkpw(enteredPassword, passwordHash)) {
            LOGGER.warn("Attempted login with passwords that do not match");
            throw new IllegalArgumentException("An incorrect email or password was entered");
        }
        return true;
    }
}


