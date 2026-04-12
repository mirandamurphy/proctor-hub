package com.proctorhub.dao;

public interface UserRoleRepository {

    boolean instIdExists(String instId);
    int findRoleId(String instId);
}

