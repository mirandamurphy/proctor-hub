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

    @Test
    void matches_shouldReturnTrue_whenPasswordMatchesHash() {
       PasswordService passwordService = new PasswordService();
        String password = "myPassword";
        String hash = passwordService.hashPassword(password);

        assertTrue(passwordService.matches(password, hash));
    }

    @Test
    void matches_shouldReturnFalse_whenPasswordDoesNotMatchHash() {
        PasswordService passwordService = new PasswordService();
        String password = "myPassword";
        String hash = passwordService.hashPassword(password);

        assertFalse(passwordService.matches("wrongPassword", hash));
    }

    @Test
    void matches_shouldReturnFalse_whenHashIsNull() {
        PasswordService passwordService = new PasswordService();
        assertFalse(passwordService.matches("myPassword", null));
    }

    @Test
    void hashPassword_shouldReturnDifferentHashEachTime() {
        PasswordService passwordService = new PasswordService();
        String password = "myPassword";

        String hash1 = passwordService.hashPassword(password);
        String hash2 = passwordService.hashPassword(password);

        assertNotEquals(hash1, hash2);
    }

    @Test
    void hashPassword_shouldReturnHashThatMatchesOriginalPassword() {
        PasswordService passwordService = new PasswordService();
        String password = "myPassword";

        String hash = passwordService.hashPassword(password);

        assertTrue(passwordService.matches(password, hash));
    }



}
