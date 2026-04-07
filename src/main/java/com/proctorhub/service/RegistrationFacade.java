package com.proctorhub.service;

import com.proctorhub.model.User;
import org.slf4j.LoggerFactory;

/**
 * Unified interface for user registration and login for client
 * @author Miranda
 */

public class RegistrationFacade {

    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(RegistrationFacade.class);
    private final UserService userService;
    private final EmailService emailService;

    public RegistrationFacade(UserService userService, EmailService emailService) {
        this.userService = userService;
        this.emailService = emailService;
    }

    public String register(String instId, String email, String firstName, String lastName,
                         String password, String confirmPassword){
        userService.validateRegistration(instId, email, firstName, lastName, password, confirmPassword);
        String passwordHash =  userService.hashPassword(password);
        if(userService.createNewUser(instId, email, firstName, lastName, passwordHash)) {
            return emailService.sendVerificationEmail(email);
        }
        LOGGER.error("New user was not created because createNewUser() in UserDao returned false for instId: {} email: {}", instId, email);
        throw new IllegalArgumentException("Failed to create new user");
    }

    public void verifyAccount(String instId, String enteredToken, String token){
        userService.validateAccount(instId, enteredToken, token);
    }

    public String resendToken(String email){
        return emailService.sendVerificationEmail(email);
    }


}
