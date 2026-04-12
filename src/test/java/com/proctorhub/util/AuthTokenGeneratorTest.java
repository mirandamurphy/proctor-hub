package com.proctorhub.util;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;


class AuthTokenGeneratorTest {


    @Test
    void generateVerificationToken_shouldReturnNonNullNonEmptyString() {
        String urlToken = AuthTokenGenerator.generateVerificationToken();
        assertNotNull(urlToken);
        assertFalse(urlToken.isEmpty());
    }

    @Test
    void generateVerificationToken_shouldReturnDifferentValuesEachTime() {
        String token1 = AuthTokenGenerator.generateVerificationToken();
        String token2 = AuthTokenGenerator.generateVerificationToken();
        assertNotEquals(token1, token2);
    }

    @Test
    void generateVerificationToken_shouldBeValidBase64Encoding(){
        String token = AuthTokenGenerator.generateVerificationToken();
        assertDoesNotThrow(() -> {
            java.util.Base64.getDecoder().decode(token);
        });
    }
}