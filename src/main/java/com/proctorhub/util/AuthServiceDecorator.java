package com.proctorhub.util;

import com.proctorhub.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AuthServiceDecorator implements AuthService {
    private UserAuthentication auth;
    private UserService userService;
    private static final Logger LOGGER = LoggerFactory.getLogger(AuthServiceDecorator.class);

    @Override
    public boolean authUserLogin(String email, String password) {
        LOGGER.info("Authentication attempt for email:  {}", email);

        boolean result = auth.authUserLogin(email, password);



        return false;
    }
}
