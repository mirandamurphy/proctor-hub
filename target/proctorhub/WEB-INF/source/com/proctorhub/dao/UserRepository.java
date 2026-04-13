package com.proctorhub.dao;

import com.proctorhub.model.User;

/**
 * Defines data access operations for {@link User} entities.
 */
public interface UserRepository {

    boolean saveUser(User user);
    boolean emailExists(String email);
    User findByEmail(String email);
    void markVerified(String instId);
}
