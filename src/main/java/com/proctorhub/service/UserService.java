package com.proctorhub.service;

import com.proctorhub.model.User;
import com.proctorhub.dao.UserRepository;
import com.proctorhub.dao.UserRoleRepository;
import com.proctorhub.model.UserBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;


public class UserService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;

    public UserService(UserRepository userRepository, UserRoleRepository userRoleRepository) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
    }









}


