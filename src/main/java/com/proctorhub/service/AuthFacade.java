package com.proctorhub.service;

import com.proctorhub.model.User;
import org.slf4j.LoggerFactory;

public class AuthFacade {
    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(AuthFacade.class);
    private final UserService userService;

    public AuthFacade(UserService userService){
        this.userService = userService;
    }

    public User login(String email, String password){
        return userService.verifyLoginCredentials(email, password);
    }

}
