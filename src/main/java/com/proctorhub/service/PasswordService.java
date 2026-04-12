package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PasswordService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PasswordService.class);


    public boolean validatePassword(String enteredPassword, String passwordHash) {
        if ((passwordHash == null) || !BCrypt.checkpw(enteredPassword, passwordHash)) {
            LOGGER.warn("Attempted login with passwords that do not match");
            throw new IllegalArgumentException("An incorrect email or password was entered");
        }
        return true;
    }

    public String hashPassword(String password) {
        password = BCrypt.hashpw(password, BCrypt.gensalt());
        return password;
    }
}
