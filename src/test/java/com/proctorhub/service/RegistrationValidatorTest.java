package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;
import com.proctorhub.dao.UserRoleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RegistrationValidatorTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserRoleRepository userRoleRepository;

    @InjectMocks
    private RegistrationValidator registrationValidator;


    private static final String VALID_INST_ID = "3636038";
    private static final String VALID_EMAIL = "test@example.com";
    private static final String VALID_FIRST = "Sally";
    private static final String VALID_LAST = "Smith";
    private static final String VALID_PASSWORD = "password";

    @BeforeEach
    void setUpHappyPathInputMocks() {
        lenient().when(userRoleRepository.instIdExists(VALID_INST_ID)).thenReturn(true);
        lenient().when(userRepository.emailExists(VALID_EMAIL)).thenReturn(false);
    }

    @Test
    void validateRegistration_shouldNotThrowExceptionWhenAllInputsAreValid() {
        assertDoesNotThrow(() -> registrationValidator.validateRegistration(
                VALID_INST_ID, VALID_EMAIL, VALID_FIRST, VALID_LAST,
                VALID_PASSWORD, VALID_PASSWORD
        ));
    }

    @Test
    void validateRegistration_shouldThrowExceptionWhenInstIdDoesNotExist() {
        when(userRoleRepository.instIdExists("INVALID")).thenReturn(false);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        "INVALID",
                        VALID_EMAIL,
                        VALID_FIRST,
                        VALID_LAST,
                        VALID_PASSWORD,
                        VALID_PASSWORD
                )
        );
        assertTrue(ex.getMessage().contains("Institution ID is invalid"));
    }

    @Test
    void validateRegistration_shouldThrowExceptionWhenEmailFormatIsInvalid() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        VALID_INST_ID,
                        "not-an-email",
                        VALID_FIRST,
                        VALID_LAST,
                        VALID_PASSWORD,
                        VALID_PASSWORD
                )
        );
        assertTrue(exception.getMessage().contains("Email is invalid"));
    }

    @Test
    void validateRegistration_shouldThrowExceptionWhenEmailIsAlreadyRegistered() {
        when(userRepository.emailExists(VALID_EMAIL)).thenReturn(true);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        VALID_INST_ID,
                        VALID_EMAIL,
                        VALID_FIRST,
                        VALID_LAST,
                        VALID_PASSWORD,
                        VALID_PASSWORD
                )
        );
        assertTrue(exception.getMessage().contains("Email already registered"));
    }

    @Test
    void validateRegistration_shouldThrowExceptionWhenFirstNameIsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        VALID_INST_ID,
                        VALID_EMAIL,
                        "",
                        VALID_LAST,
                        VALID_PASSWORD,
                        VALID_PASSWORD
                )
        );
    }

    @Test
    void validateRegistration_shouldThrowExceptionWhenFirstNameIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        VALID_INST_ID, VALID_EMAIL,
                        null,
                        VALID_LAST,
                        VALID_PASSWORD,
                        VALID_PASSWORD
                )
        );
    }

    @Test
    void validateRegistration_shouldThrowExceptionWhenLastNameIsEmpty() {
        assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        VALID_INST_ID,
                        VALID_EMAIL,
                        VALID_FIRST,
                        "",
                        VALID_PASSWORD,
                        VALID_PASSWORD
                )
        );
    }

    @Test
    void validateRegistration_shouldThrowExceptionWhenLastNameIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        VALID_INST_ID,
                        VALID_EMAIL,
                        VALID_FIRST,
                        null,
                        VALID_PASSWORD,
                        VALID_PASSWORD
                )
        );
    }

    @Test
    void validateRegistration_shouldThrowExceptionWhenPasswordsDoNotMatch() {
        assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        VALID_INST_ID,
                        VALID_EMAIL,
                        VALID_FIRST,
                        VALID_LAST,
                        VALID_PASSWORD,
                        "DifferentPassword1!"
                )
        );
    }

    @Test
    void validateRegistration_shouldNotCheckEmailExistsWhenEmailFormatIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> registrationValidator.validateRegistration(
                        VALID_INST_ID,
                        "bad-email",
                        VALID_FIRST,
                        VALID_LAST,
                        VALID_PASSWORD,
                        VALID_PASSWORD
                )
        );
        verify(userRepository, never()).emailExists(anyString());
    }
}