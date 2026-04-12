package com.proctorhub.dao;

import com.proctorhub.model.User;

public interface UserRepository {

    boolean insertUser(User user);
    boolean emailExists(String email);
    User findByEmail(String email);
    void markVerified(String instId);
}
