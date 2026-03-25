package com.proctorhub.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailServiceTest {

    @Test
    void sendVerificationEmail_validEmailShouldReturnToken() {
        EmailService emailService = new EmailService();
        String emailToken = emailService.sendVerificationEmail("test@example.com");
        assertNotNull(emailToken);
        assertFalse(emailToken.isEmpty());
    }

    @Test
    void sendVerificationEmail_validEmailShouldReturnValidBase64Encoding() {
        EmailService emailService = new EmailService();
        String emailToken = emailService.sendVerificationEmail("test@example.com");

        assertDoesNotThrow(() -> {
            java.util.Base64.getUrlDecoder().decode(emailToken);
        });
    }

    @Test
    void sendVerificationEmail_invalidEmailShouldThrowException() {
        EmailService emailService = new EmailService();
        assertThrows(IllegalArgumentException.class, () -> {
            emailService.sendVerificationEmail("invalidEmail");
        });
    }

    @Test
    void sendVerificationEmail_nullEmailShouldThrowException() {
        EmailService emailService = new EmailService();
        assertThrows(IllegalArgumentException.class, () -> {
            emailService.sendVerificationEmail(null);
        });
    }

    @Test
    void sendVerificationEmail_emailWithSpacesShouldThrowException() {
        EmailService emailService = new EmailService();
        assertThrows(IllegalArgumentException.class, () -> {
            emailService.sendVerificationEmail("test @example.com");
        });
    }

    @Test
    void sendVerificationEmail_emptyEmailShouldThrowException() {
        EmailService emailService = new EmailService();
        assertThrows(IllegalArgumentException.class, () -> {
            emailService.sendVerificationEmail("");
        });
    }

    @Test
    void sendVerificationEmail_sameValidEmailShouldReturnDifferentValuesEachTime() {
        EmailService emailService = new EmailService();
        String emailToken1 = emailService.sendVerificationEmail("test@example.com");
        String emailToken2 = emailService.sendVerificationEmail("test@example.com");

        assertNotEquals(emailToken1, emailToken2);
    }

}