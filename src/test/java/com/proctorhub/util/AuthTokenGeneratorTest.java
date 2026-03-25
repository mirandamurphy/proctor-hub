package com.proctorhub.util;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;


class AuthTokenGeneratorTest {


    @Test
    void generateURLToken_shouldReturnNonNullNonEmptyString() {
        String urlToken = AuthTokenGenerator.generateURLToken();
        assertNotNull(urlToken);
        assertFalse(urlToken.isEmpty());
    }

    @Test
    void generateUrlToken_shouldReturnDifferentValuesEachTime() {
        String urlToken1 = AuthTokenGenerator.generateURLToken();
        String urlToken2 = AuthTokenGenerator.generateURLToken();
        assertNotEquals(urlToken1, urlToken2);
    }

    @Test
    void generateURLToken_shouldBeUrlSafe() {
        String urlToken = AuthTokenGenerator.generateURLToken();
        assertFalse(urlToken.contains("+"));
        assertFalse(urlToken.contains("/"));
    }

    @Test
    void generateEmailToken_shouldReturnNonNullNonEmptyString() {
        String urlToken = AuthTokenGenerator.generateEmailToken();
        assertNotNull(urlToken);
        assertFalse(urlToken.isEmpty());
    }

    @Test
    void generateEmailToken_shouldReturnDifferentValuesEachTime() {
        String emailToken1 = AuthTokenGenerator.generateEmailToken();
        String emailToken2 = AuthTokenGenerator.generateEmailToken();
        assertNotEquals(emailToken1, emailToken2);
    }

    @Test
    void generateEmailToken_shouldBeValidBase64Encoding(){
        String emailToken = AuthTokenGenerator.generateEmailToken();
        assertDoesNotThrow(() -> {
            java.util.Base64.getDecoder().decode(emailToken);
        });
    }
}