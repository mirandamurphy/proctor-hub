package com.proctorhub.util;

/**
 * Decorator Pattern: CONCRETE DECORATOR
 * @author Miranda
 */
public class UserAuthentication implements AuthService {


    @Override
    public boolean authLogin(String email, String password) {
        return false;
    }

    @Override
    public boolean authRegistration(String instId, String email, String password, String confirmPassword) throws IllegalArgumentException {
        return false;
    }


}
