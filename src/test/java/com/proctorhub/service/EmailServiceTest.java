package com.proctorhub.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailServiceTest {

    @Test
    void sendVerificationEmail_shouldReturnToken() {
        String emailToken = EmailService.sendVerificationEmail("test@example.com");
        assertNotNull(emailToken);
        assertFalse(emailToken.isEmpty());
    }

    @Test
    void sendVerificationEmail_shouldReturnValidBase64Encoding() {
        String emailToken = EmailService.sendVerificationEmail("test@example.com");

        assertDoesNotThrow(() -> {
            java.util.Base64.getUrlDecoder().decode(emailToken);
        });
    }

    @Test
    void sendVerificationEmail_shouldReturnDifferentValuesEachTime() {
        String emailToken1 = EmailService.sendVerificationEmail("test@example.com");
        String emailToken2 = EmailService.sendVerificationEmail("test@example.com");

        assertNotEquals(emailToken1, emailToken2);
    }

    @Test
    void sendVerificationEmail_nullEmailShould() {
        String emailToken1 = EmailService.sendVerificationEmail("test@example.com");
        String emailToken2 = EmailService.sendVerificationEmail("test@example.com");

        assertNotEquals(emailToken1, emailToken2);
    }


}