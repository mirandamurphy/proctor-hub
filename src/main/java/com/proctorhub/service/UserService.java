package com.proctorhub.service;

import com.proctorhub.repository.UserRepository;
import com.proctorhub.user.User;

public class UserService {

    private UserRepository userRepo;

    /**
     * Calls createUser() from UserRepository (UserDao implementation used)
     * Creates a User record in the database
     * @author Miranda
     * @param user
     * @return user
     */
    public User register(User user){
        userRepo.createUser(user);
        return user;
    }
}
