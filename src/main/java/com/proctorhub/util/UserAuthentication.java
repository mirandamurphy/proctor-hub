package com.proctorhub.util;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.beans.User;
import com.proctorhub.dao.UserDao;
import com.proctorhub.exceptions.InvalidCredentialsException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Decorator Pattern: CONCRETE DECORATOR
 * Handles validation for user login and registration
 * @author Miranda
 */
public class UserAuthentication implements AuthService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserAuthentication.class);


    // Validates if email exists
    @Override
    public boolean authLogin(String email, String password) throws IllegalArgumentException {
        LOGGER.info("Email validation attempt for email:  {}", email);
    }

    @Override
    public boolean authRegistration(String instId, String email, String password, String confirmPassword) throws IllegalArgumentException {
        LOGGER.info("Registration authentication attempt for email:  {}", email);
        return false;
    }

    public User verifyLoginCredentials(String email, String password) throws InvalidCredentialsException {

        if (!userDao.doesEmailExist(email)) {
            throw new InvalidCredentialsException("Invalid email");
        }

        User user = userDao.getUserByEmail(email);

        if (user.getVerifiedStatus()) {
            if (!BCrypt.checkpw(password, user.getPassword())) {
                throw new InvalidCredentialsException("Invalid password");
            }
        }
        return user;
    }

}
