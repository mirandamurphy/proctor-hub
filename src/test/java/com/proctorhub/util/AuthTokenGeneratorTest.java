package com.proctorhub.util;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;


class AuthTokenGeneratorTest {


    @Test
    void generateEmailToken_shouldReturnNonNullNonEmptyString() {
        String urlToken = AuthTokenGenerator.generateEmailToken();
        assertNotNull(urlToken);
        assertFalse(urlToken.isEmpty());
    }

    @Test
    void generateEmailToken_shouldReturnDifferentValuesEachTime() {
        String token1 = AuthTokenGenerator.generateEmailToken();
        String token2 = AuthTokenGenerator.generateEmailToken();
        assertNotEquals(token1, token2);
    }

    @Test
    void generateEmailToken_shouldBeValidBase64Encoding(){
        String token = AuthTokenGenerator.generateEmailToken();
        assertDoesNotThrow(() -> {
            java.util.Base64.getDecoder().decode(token);
        });
    }
}