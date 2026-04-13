package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.enterprise.context.ApplicationScoped;

/**
 * Service for password hashing and comparison
 */
@ApplicationScoped
public class PasswordService {

    private static final Logger LOGGER = LoggerFactory.getLogger(PasswordService.class);


    /**
     * Checks if the password entered matches the password associated with a user account
     *
     * @param enteredPassword the plaintext password the user
     * @param passwordHash    the encrypted password stored in the database
     * @return true if the password matches the hash, false otherwise
     */
    public boolean matches(String enteredPassword, String passwordHash) {
        if (passwordHash != null && BCrypt.checkpw(enteredPassword, passwordHash)) {
            return true;
        }
        LOGGER.warn("Attempted login with passwords that do not match");
        return false;
    }


    /**
     * Hashes a plaintext password using BCrypt.
     *
     * @param password the plaintext password to hash
     * @return the BCrypt hash
     */
    public String hashPassword(String password) {
        return BCrypt.hashpw(password, BCrypt.gensalt());
    }
}
