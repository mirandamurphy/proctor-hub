package com.proctorhub.service;

import com.proctorhub.dao.UserRoleRepository;
import com.proctorhub.dao.UserRepository;
import com.proctorhub.model.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegistrationServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserRoleRepository userRoleRepository;

    @InjectMocks
    private RegistrationService registrationService;

    private static final String EMAIL = "test@example.com";
    private static final String PASSWORD_HASH = "password";
    private static final String INST_ID = "3636038";
    private static final String FIRST_NAME = "Sally";
    private static final String LAST_NAME = "Smith";
    private static final int ROLE_ID = 3;

    @Test
    void registerUser_shouldReturnTrue_whenUserIsSavedSuccessfully() {
        when(userRoleRepository.findRoleId(INST_ID)).thenReturn(ROLE_ID);
        when(userRepository.saveUser(any(User.class))).thenReturn(true);

        boolean result = registrationService.
                registerUser(EMAIL, PASSWORD_HASH, INST_ID, FIRST_NAME, LAST_NAME);

        assertTrue(result);
    }

    @Test
    void registerUser_shouldReturnFalse_whenUserSaveFails() {
        when(userRoleRepository.findRoleId(INST_ID)).thenReturn(ROLE_ID);
        when(userRepository.saveUser(any(User.class))).thenReturn(false);

        boolean result = registrationService
                .registerUser(EMAIL, PASSWORD_HASH, INST_ID, FIRST_NAME, LAST_NAME);

        assertFalse(result);
    }

    @Test
    void registerUser_shouldLookUpRoleId_usingProvidedInstId() {
        when(userRoleRepository.findRoleId(INST_ID)).thenReturn(ROLE_ID);
        when(userRepository.saveUser(any(User.class))).thenReturn(true);

        registrationService
                .registerUser(EMAIL, PASSWORD_HASH, INST_ID, FIRST_NAME, LAST_NAME);

        verify(userRoleRepository).findRoleId(INST_ID);
    }

    @Test
    void registerUser_shouldBuildUserWithCorrectFields_beforeSaving() {
        when(userRoleRepository.findRoleId(INST_ID)).thenReturn(ROLE_ID);
        ArgumentCaptor<User> userCaptor = ArgumentCaptor.forClass(User.class);
        when(userRepository.saveUser(userCaptor.capture())).thenReturn(true);

        registrationService.registerUser(EMAIL, PASSWORD_HASH, INST_ID, FIRST_NAME, LAST_NAME);

        User savedUser = userCaptor.getValue();
        assertAll(
                () -> assertEquals(EMAIL, savedUser.getEmail()),
                () -> assertEquals(PASSWORD_HASH, savedUser.getPasswordHash()),
                () -> assertEquals(INST_ID, savedUser.getInstId()),
                () -> assertEquals(FIRST_NAME, savedUser.getFirstName()),
                () -> assertEquals(LAST_NAME, savedUser.getLastName()),
                () -> assertEquals(ROLE_ID, savedUser.getRoleId())
        );
    }

    @Test
    void registerUser_shouldNotSaveUser_whenRoleIdLookupThrowsException() {
        when(userRoleRepository.findRoleId(INST_ID))
                .thenThrow(new RuntimeException("DB error"));

        assertThrows(RuntimeException.class, () ->
                registrationService
                        .registerUser(EMAIL, PASSWORD_HASH, INST_ID, FIRST_NAME, LAST_NAME));

        verify(userRepository, never()).saveUser(any());
    }
}
