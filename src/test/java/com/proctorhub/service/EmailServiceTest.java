package com.proctorhub.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailServiceTest {

    @Test
    void sendVerificationEmail_validEmailShouldReturnToken() {
        String emailToken = EmailService.sendVerificationEmail("test@example.com");
        assertNotNull(emailToken);
        assertFalse(emailToken.isEmpty());
    }

    @Test
    void sendVerificationEmail_validEmailShouldReturnValidBase64Encoding() {
        String emailToken = EmailService.sendVerificationEmail("test@example.com");

        assertDoesNotThrow(() -> {
            java.util.Base64.getUrlDecoder().decode(emailToken);
        });
    }

    @Test
    void sendVerificationEmail_invalidEmailShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            EmailService.sendVerificationEmail("invalidEmail");
        });
    }

    @Test
    void sendVerificationEmail_nullEmailShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            EmailService.sendVerificationEmail(null);
        });
    }

    @Test
    void sendVerificationEmail_emailWithSpacesShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            EmailService.sendVerificationEmail("test @example.com");
        });
    }

    @Test
    void sendVerificationEmail_emptyEmailShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> {
            EmailService.sendVerificationEmail("");
        });
    }

    @Test
    void sendVerificationEmail_sameValidEmailShouldReturnDifferentValuesEachTime() {
        String emailToken1 = EmailService.sendVerificationEmail("test@example.com");
        String emailToken2 = EmailService.sendVerificationEmail("test@example.com");

        assertNotEquals(emailToken1, emailToken2);
    }

}