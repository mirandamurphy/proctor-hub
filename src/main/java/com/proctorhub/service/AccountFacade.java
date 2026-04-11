package com.proctorhub.service;

import com.proctorhub.model.User;


public class AccountFacade {
    private final UserService userService;

    public AccountFacade(UserService userService){
        this.userService = userService;
    }


    public User login(String email, String password){
        return userService.authenticateLogin(email, password);
    }


}
