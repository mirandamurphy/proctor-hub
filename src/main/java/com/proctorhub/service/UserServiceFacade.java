package com.proctorhub.service;

import com.proctorhub.model.User;

public class UserServiceFacade {

    private final UserService userService;
    private final EmailService emailService;

    public UserServiceFacade(UserService userService, EmailService emailService) {
        this.userService = userService;
        this.emailService = emailService;
    }


    public User login(String email, String password){
        return userService.verifyLoginCredentials(email, password);
    }

    public String register(String instId, String email, String firstName, String lastName,
                         String password, String confirmPassword){
        userService.registerUser(instId, email, firstName, lastName, password, confirmPassword);
        String passwordHash =  userService.hashPassword(password, password);
        userService.createNewUser(instId, email, firstName, lastName, password);
        return emailService.sendVerificationEmail(email);
    }



    public void verifyAccount(String instId, String enteredToken, String emailToken){
        userService.validateAccount(instId, enteredToken, emailToken);
    }

    public User logout(String email){

    }


    void logout();
    void resetPassword();

}
