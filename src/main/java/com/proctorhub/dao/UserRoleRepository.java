package com.proctorhub.dao;

/**
 * Defines data access operations for user-role relationships.
 */
public interface UserRoleRepository {

    boolean instIdExists(String instId);
    int findRoleId(String instId);
}

