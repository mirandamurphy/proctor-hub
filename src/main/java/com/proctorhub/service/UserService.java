package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.model.User;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.util.ValidationUtils;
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
            throw new IllegalArgumentException("Inst id does not exist");
        }

        if (!ValidationUtils.emailPatternMatches(email)) {
            LOGGER.warn("Registration attempt with invalid email format");
            throw new IllegalArgumentException("Invalid email format");
        }

        if (userDao.doesEmailExist(email)) {
            LOGGER.warn("Registration attempt with email already registered to an account");
            throw new IllegalArgumentException("Email already registered to an account");
        }

        if (ValidationUtils.isNameNullOrEmpty(firstName)) {
            LOGGER.warn("Registration attempt with empty First Name");
            throw new IllegalArgumentException("First Name is empty");
        }

        if (ValidationUtils.isNameNullOrEmpty(lastName)) {
            LOGGER.warn("Registration attempt with empty Last Name");
            throw new IllegalArgumentException("Last Name is empty");
        }

        if (!ValidationUtils.doPasswordsMatch(password, confirmPassword)) {
            LOGGER.warn("Registration attempt with passwords that do not match");
            throw new IllegalArgumentException("Passwords do not match");
        }
    }

    public void validateEmailTokenInput(String enteredEmailToken, String emailToken) {
        if (!Objects.equals(enteredEmailToken, emailToken)) {
            LOGGER.warn("Account verification tokens do not match");
            throw new IllegalArgumentException("Code does not match");
        }
        LOGGER.info("Email tokens match, entered token: {}, sent token: {}: ", enteredEmailToken, emailToken);
    }

    // creates new user and gets roleId for instId entered
    public boolean createNewUser(String instId, String email, String firstName, String lastName, String passwordHash) {
        int roleId = userRoleDao.getRoleByInstId(instId);
        User user = new User(instId, email, firstName, lastName, passwordHash, roleId);
        if(userDao.insertNewUser(user)){
            LOGGER.info("Successfully inserted new user with inst id: {} and email: {} ", instId, email);
            return true;
        }
        return false;
    }

    public String hashPassword(String password, String confirmPassword) {
        // hash password
        confirmPassword = null;
        String passwordHash = BCrypt.hashpw(password, BCrypt.gensalt());
        password = null;
        return passwordHash;
    }

    public void registerUser(String instId, String email, String firstName, String lastName, String password, String confirmPassword) {
        validateRegistrationInput(instId, email, firstName, lastName, password, confirmPassword);

    }

    public void validateAccount(String instId, String enteredToken, String emailToken) {
        validateEmailTokenInput(enteredToken, emailToken);
        userDao.updateVerificationStatus(instId);
    }

    public User verifyLoginCredentials(String email, String enteredPassword) {
        User user = userDao.getUserByEmail(email);
        if(user == null){
            LOGGER.warn("Login attempt with email: {} that does not exist in system", email);
            throw new IllegalArgumentException("Email does not exist in system");
        }

        validatePassword(enteredPassword, user.getPasswordHash());

            if (!user.getVerifiedStatus()) {
                LOGGER.warn("Attempted login with an account that is not verified");
                throw new IllegalArgumentException("Account is not verified. Please verify account by email.");
            }
            return user;
        }


    public void validatePassword(String enteredPassword, String passwordHash) {
        if (passwordHash == null || !BCrypt.checkpw(enteredPassword, passwordHash)) {
            LOGGER.warn("Attempted login with passwords that do not match");
            throw new IllegalArgumentException("Invalid email or password");
        }
    }
}


