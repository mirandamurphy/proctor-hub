package com.proctorhub.util;

import com.proctorhub.beans.User;

/**
 * Decorator Pattern: COMPONENT
 * @author Miranda
 */
public interface AuthService {
    boolean authLogin(String email, String password) throws IllegalArgumentException;
    boolean authRegistration(String instId, String email, String password, String confirmPassword) throws IllegalArgumentException;
}
