package com.proctorhub.util;

import com.proctorhub.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Decorator Pattern: DECORATOR
 * @author Miranda
 */
public class AuthServiceDecorator implements AuthService {
    private UserAuthentication auth;
    private UserService userService;
    private static final Logger LOGGER = LoggerFactory.getLogger(AuthServiceDecorator.class);

    @Override
    public boolean authLogin(String email, String password) {
        LOGGER.info("Login Authentication attempt for email:  {}", email);

        boolean result = auth.authLogin(email, password);



        return false;
    }

    @Override
    public boolean authRegistration(String instId, String email, String password, String confirmPassword) throws IllegalArgumentException {
        LOGGER.info("Registration Authentication attempt for instId:  {}", instId);
        return false;
    }
}
