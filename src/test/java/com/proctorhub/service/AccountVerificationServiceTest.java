package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class AccountVerificationServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private TokenValidator tokenValidator;

    @InjectMocks
    private AccountVerificationService accountVerificationService;

    private static final String INST_ID = "3636038";
    private static final String VALID_TOKEN = "abc==";
    private static final String ENTERED_TOKEN = "abc==";

    @Test
    void markAccountVerified_shouldCallValidateVerificationToken_withCorrectTokens() {
        accountVerificationService.markAccountVerified(INST_ID, ENTERED_TOKEN, VALID_TOKEN);

        verify(tokenValidator).validateVerificationToken(ENTERED_TOKEN, VALID_TOKEN);
    }

    @Test
    void markAccountVerified_shouldCallMarkVerified_afterSuccessfulTokenValidation() {
        accountVerificationService.markAccountVerified(INST_ID, ENTERED_TOKEN, VALID_TOKEN);

        verify(userRepository).markVerified(INST_ID);
    }

    @Test
    void markAccountVerified_shouldNotMarkVerified_whenTokenValidationThrowsException() {
        doThrow(new IllegalArgumentException("Invalid token"))
                .when(tokenValidator).validateVerificationToken(anyString(), anyString());

        assertThrows(IllegalArgumentException.class, () ->
                accountVerificationService.markAccountVerified(INST_ID, "wrong-token", VALID_TOKEN));

        verify(userRepository, never()).markVerified(any());
    }
}
