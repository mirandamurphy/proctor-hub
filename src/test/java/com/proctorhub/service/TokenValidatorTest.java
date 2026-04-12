package com.proctorhub.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TokenValidatorTest {

    private final TokenValidator tokenValidator = new TokenValidator();

    @Test
    void validateVerificationToken_shouldPassWhenTokensMatch() {
        assertDoesNotThrow(() ->
                tokenValidator.validateVerificationToken("abc123", "abc123")
        );
    }

    @Test
    void validateVerificationToken_shouldThrowWhenTokensDoNotMatch() {
        assertThrows(IllegalArgumentException.class, () ->
                tokenValidator.validateVerificationToken("wrong", "abc123")
        );
    }

    @Test
    void validateVerificationToken_shouldThrowWithCorrectMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                tokenValidator.validateVerificationToken("wrong", "abc123")
        );
        assertTrue(ex.getMessage().contains("Incorrect code"));
    }

    @Test
    void validateVerificationToken_shouldThrowWhenEnteredTokenIsNull() {
        assertThrows(IllegalArgumentException.class, () ->
                tokenValidator.validateVerificationToken(null, "abc123")
        );
    }

    @Test
    void validateVerificationToken_shouldThrowWhenStoredTokenIsNull() {
        assertThrows(IllegalArgumentException.class, () ->
                tokenValidator.validateVerificationToken("abc123", null)
        );
    }

    @Test
    void validateVerificationToken_shouldPassWhenBothTokensAreNull() {
        assertDoesNotThrow(() ->
                tokenValidator.validateVerificationToken(null, null)
        );
    }
}