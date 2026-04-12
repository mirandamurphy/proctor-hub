package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;
import com.proctorhub.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordService passwordService;

    @InjectMocks
    private LoginService loginService;

    private static final String EMAIL = "test@example.com";
    private static final String PASSWORD = "password";
    private static final String PASSWORD_HASH = "password";

    private User buildVerifiedUser() {
        User user = mock(User.class);
        when(user.getPasswordHash()).thenReturn(PASSWORD_HASH);
        when(user.isVerified()).thenReturn(true);
        when(user.getInstId()).thenReturn("3636038");
        when(user.getEmail()).thenReturn(EMAIL);
        return user;
    }

    @Test
    void authenticateUser_shouldReturnUser_whenCredentialsAreValidAndAccountIsVerified() {
        User user = buildVerifiedUser();
        when(userRepository.findByEmail(EMAIL)).thenReturn(user);
        when(passwordService.matches(PASSWORD, PASSWORD_HASH)).thenReturn(true);

        User result = loginService.authenticateUser(EMAIL, PASSWORD);

        assertNotNull(result);
        assertEquals(user, result);
    }

    @Test
    void authenticateUser_shouldThrowIllegalArgumentException_whenUserDoesNotExist() {
        when(userRepository.findByEmail(EMAIL)).thenReturn(null);

        assertThrows(IllegalArgumentException.class,
                () -> loginService.authenticateUser(EMAIL, PASSWORD));
    }

    @Test
    void authenticateUser_shouldThrowIllegalArgumentException_whenPasswordDoesNotMatch() {
        User user = mock(User.class);
        when(user.getPasswordHash()).thenReturn(PASSWORD_HASH);
        when(userRepository.findByEmail(EMAIL)).thenReturn(user);
        when(passwordService.matches(PASSWORD, PASSWORD_HASH)).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> loginService.authenticateUser(EMAIL, PASSWORD));
    }

    @Test
    void authenticateUser_shouldThrowIllegalArgumentException_whenAccountIsNotVerified() {
        User user = mock(User.class);
        when(user.getPasswordHash()).thenReturn(PASSWORD_HASH);
        when(user.isVerified()).thenReturn(false);
        when(userRepository.findByEmail(EMAIL)).thenReturn(user);
        when(passwordService.matches(PASSWORD, PASSWORD_HASH)).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> loginService.authenticateUser(EMAIL, PASSWORD));

        assertTrue(exception.getMessage().contains("not verified"));
    }

    @Test
    void authenticateUser_shouldNeverCheckVerification_whenPasswordCheckFails() {
        User user = mock(User.class);
        when(user.getPasswordHash()).thenReturn(PASSWORD_HASH);
        when(userRepository.findByEmail(EMAIL)).thenReturn(user);
        when(passwordService.matches(PASSWORD, PASSWORD_HASH)).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> loginService.authenticateUser(EMAIL, PASSWORD));

        verify(user, never()).isVerified();
    }
}