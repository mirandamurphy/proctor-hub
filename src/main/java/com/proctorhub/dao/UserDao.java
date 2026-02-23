package com.proctorhub.dao;

import com.proctorhub.repository.UserRepository;
import com.proctorhub.user.User;

import java.util.Map;

/**
 * This class handles all DB logic
 */
public class UserDao implements UserRepository {
    @Override
    public Map<String, User> readUsers() {
        return Map.of();
    }

    @Override
    public User readUser(String id) {
        return null;
    }

    @Override
    public void createUser(User user) {

    }

    @Override
    public void updateUser(User user) {

    }
}
