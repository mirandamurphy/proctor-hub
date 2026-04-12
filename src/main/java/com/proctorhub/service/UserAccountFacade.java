package com.proctorhub.service;

import com.proctorhub.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class UserAccountFacade {

    private final RegistrationValidator registrationValidator;
    private final RegistrationService registrationService;
    private final AccountVerificationService accountVerificationService;
    private final LoginService loginService;
    private final EmailService emailService;
    private final PasswordService passwordService;

    private static final Logger LOGGER = LoggerFactory.getLogger(UserAccountFacade.class);

    public UserAccountFacade(RegistrationValidator registrationValidator, RegistrationService registrationService, AccountVerificationService accountVerificationService, LoginService loginService, EmailService emailService, PasswordService passwordService) {
        this.registrationValidator = registrationValidator;
        this.registrationService = registrationService;
        this.accountVerificationService = accountVerificationService;
        this.loginService = loginService;
        this.emailService = emailService;
        this.passwordService = passwordService;
    }

    public String register(String email, String password, String confirmPassword, String instId, String firstName, String lastName){
        registrationValidator.validateInput(email, password, confirmPassword, instId, firstName, lastName);
        String passwordHash =  passwordService.hashPassword(password);
        if(registrationService.createUser(email, passwordHash, instId, firstName, lastName)) {
            return emailService.sendVerificationEmail(email);
        }
        LOGGER.error("New user was not created because createNewUser() in UserDao returned false for instId: {} email: {}", instId, email);
        throw new IllegalArgumentException("Failed to create new user");
    }

    public String resendVerificationEmail(String email){
        return emailService.sendVerificationEmail(email);
    }

    public void verifyAccount(String instId, String enteredToken, String token){
        accountVerificationService.authenticateAccount(instId, enteredToken, token);
    }

    public User login(String email, String password){
        return loginService.authenticateLogin(email, password);
    }


}
