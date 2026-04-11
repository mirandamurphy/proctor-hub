package com.proctorhub.service;

import com.proctorhub.model.User;
import org.slf4j.LoggerFactory;

public class AccountFacade {
    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(AccountFacade.class);
    private final UserService userService;

    public AccountFacade(UserService userService){
        this.userService = userService;
    }


    public User login(String email, String password){
        return userService.authenticateLogin(email, password);
    }


}
