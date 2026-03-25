package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.model.User;
import com.proctorhub.model.UserRole;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.exceptions.InvalidCredentialsException;
import com.proctorhub.util.AuthService;
import com.proctorhub.util.ValidationUtils;

import java.util.Optional;

/**
 * UserService calls DAO methods, applies business rules (validations, workflows) and throws business exceptions
 * Decorator Pattern: Concrete Component
 * Handles business logic for User
 * @author Miranda
 */

public class UserService implements AuthService {

    private UserDao userDao = new UserDao();
    private UserRoleDao userRoleDao = new UserRoleDao();

    public void registerUser(String instId, String email, String password, String confirmPassword) throws InvalidCredentialsException {

        if (!userRoleDao.isValidInstitutionId(instId)) {
            throw new InvalidCredentialsException("Institution ID does not exist in system");
        }

        if (userDao.doesEmailExist(email)) {
            throw new InvalidCredentialsException("Email is already associated with an account");
        }

        if (!ValidationUtils.emailPatternMatches(email)) {
            throw new InvalidCredentialsException("Not a valid email format");
        }

        if (!ValidationUtils.passwordsMatch(password, confirmPassword)) {
            throw new InvalidCredentialsException("Passwords do not match");
        }

        // discard extra password variable if validation passes
        confirmPassword = null;
        // reassign password to minimize exposure of plain text password in memory
        password = BCrypt.hashpw(password, BCrypt.gensalt());


        User user = new User(email, password, instId);


        // assign role based on instId
        Optional<UserRole> userRole = userRoleDao.getRoleByInstitutionId(user.getUserRole());
        user.setUserRole(userRole.orElse(null));
        userDao.createUser(user);

    }

    public User verifyLoginCredentials(String email, String password) throws InvalidCredentialsException {

        if (!userDao.doesEmailExist(email)) {
            throw new InvalidCredentialsException("Invalid email");
        }

        User user = userDao.getUserByEmail(email);

        if (user.getVerifiedStatus()) {
            if (!BCrypt.checkpw(password, user.getPasswordHash())) {
                throw new InvalidCredentialsException("Invalid password");
            }
        }
        return user;
    }

    @Override
    public boolean authLogin(String email, String password) {
        return false;
    }

    @Override
    public boolean authRegistration(String instId, String email, String password, String confirmPassword) throws IllegalArgumentException {
        return false;
    }
}


