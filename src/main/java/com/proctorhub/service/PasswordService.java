package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class PasswordService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PasswordService.class);


    public boolean matches(String enteredPassword, String passwordHash) {
        if (passwordHash != null && BCrypt.checkpw(enteredPassword, passwordHash)) {
            return true;
        }
        LOGGER.warn("Attempted login with passwords that do not match");
        return false;
    }

    public String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }
}
