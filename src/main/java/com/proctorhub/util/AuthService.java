package com.proctorhub.util;

public interface AuthService {
    boolean authenticateUser(String email, String password);
}
