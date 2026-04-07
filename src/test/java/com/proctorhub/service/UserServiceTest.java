package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;

import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class UserServiceTest {

    private UserDao userDao;
    private UserRoleDao userRoleDao;
    private UserService userService;

    @BeforeEach
    public void setUp() {
        userDao = mock(UserDao.class);
        userRoleDao = mock(UserRoleDao.class);
        userService = new UserService(userDao, userRoleDao);
    }

    @Test
    void validateRegistrationInput_InvalidInstIdShouldThrowException(){
        when(userRoleDao.doesInstIdExist("7474049")).thenReturn(false);
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> {
            userService.validateRegistration("test@gmail.com", "password", "password", "7464049", "Sara", "Smith");
        });
        assertEquals("Institution ID is invalid", e.getMessage());
    }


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