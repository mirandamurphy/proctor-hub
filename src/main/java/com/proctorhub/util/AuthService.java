package com.proctorhub.util;

public interface AuthService {
    boolean authUserLogin(String email, String password);
    boolean authUserReg(String instId, String email, String password)
}
