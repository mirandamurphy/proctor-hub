package com.proctorhub.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailServiceTest {

    @Test
    void sendVerificationEmail_validEmailShouldReturnToken() {
        EmailService emailService = new EmailService();
        String token = emailService.sendVerificationEmail("test@example.com");
        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    void sendVerificationEmail_validEmailShouldReturnValidBase64Encoding() {
        EmailService emailService = new EmailService();
        String token = emailService.sendVerificationEmail("test@example.com");

        assertDoesNotThrow(() -> {
            java.util.Base64.getUrlDecoder().decode(token);
        });
    }

    @Test
    void sendVerificationEmail_sameValidEmailShouldReturnDifferentValuesEachTime() {
        EmailService emailService = new EmailService();
        String token1 = emailService.sendVerificationEmail("test@example.com");
        String token2 = emailService.sendVerificationEmail("test@example.com");

        assertNotEquals(token1, token2);
    }

}