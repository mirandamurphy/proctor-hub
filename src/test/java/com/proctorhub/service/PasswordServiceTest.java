package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordServiceTest {


    @Test
    void checkPw_enteringTheSamePasswordShouldReturnTrue() {
        String password = "myPassword";
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        assertTrue(BCrypt.checkpw(password, hashedPassword));
    }

    @Test
    void checkPw_enteringDifferentPasswordsShouldReturnFalse() {
        String password = "myPassword";
        String differentPassword = "differentPassword";
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        assertFalse(BCrypt.checkpw(differentPassword, hashedPassword));
    }
}