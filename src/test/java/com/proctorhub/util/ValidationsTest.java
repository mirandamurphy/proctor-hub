package com.proctorhub.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidationsTest {

    @Test
    void isPasswordNullOrEmpty_nullShouldReturnTrue() {
        assertTrue(Validations.isPasswordNullOrEmpty(null));
    }

    @Test
    void isPasswordNullOrEmpty_emptyShouldReturnTrue() {
        assertTrue(Validations.isPasswordNullOrEmpty(""));
    }

    @Test
    void isPasswordNullOrEmpty_spacesShouldReturnTrue() {
        assertTrue(Validations.isPasswordNullOrEmpty("   "));
    }

    @Test
    void isPasswordNullOrEmpty_validPasswordShouldReturnFalse() {
        assertFalse(Validations.isPasswordNullOrEmpty("password"));
    }

    @Test
    void isPasswordNullOrEmpty_validPasswordWithSpacesShouldReturnFalse() {
        assertFalse(Validations.isPasswordNullOrEmpty("   password   "));
    }

    @Test
    void isNameNullOrEmpty_nullShouldReturnTrue() {
        assertTrue(Validations.isNameNullOrEmpty(null));
    }

    @Test
    void isNameNullOrEmpty_emptyShouldReturnTrue() {
        assertTrue(Validations.isNameNullOrEmpty(""));
    }

    @Test
    void isNameNullOrEmpty_spacesShouldReturnTrue() {
        assertTrue(Validations.isNameNullOrEmpty("     "));
    }

    @Test
    void isNameNullOrEmpty_validNameShouldReturnFalse() {
        assertFalse(Validations.isNameNullOrEmpty("Taylor"));
    }

    @Test
    void isNameNullOrEmpty_validNameWithSpacesShouldReturnFalse() {
        assertFalse(Validations.isNameNullOrEmpty("  Taylor   "));
    }

    @Test
    void passwordsThatMatchShouldReturnFalse() {
        assertFalse(Validations.passwordsMatch(null, null));
    }

    @Test
    void passwordsThatMatchShouldReturnFalse() {
        assertFalse(Validations.passwordsMatch("", ""));
    }

    @Test
     void passwordsWithSpacesThatMatchShouldReturnFalse() {
        assertFalse(Validations.passwordsMatch("  ", "  "));
    }

    @Test
    void passwordsThatMatchShouldReturnTrue() {
        assertTrue(Validations.passwordsMatch("password", "password"));
    }

    @Test
    void emailPatternMatches_emptyEmailShouldReturnFalsePattern() {
        assertFalse(Validations.emailMatchesPattern(""));
    }

    @Test
    void emailPatternMatches_nullEmailShouldReturnFalsePattern() {
        assertFalse(Validations.emailMatchesPattern(null));
    }

    @Test
    void emailPatternMatches_emailWithoutAtSignShouldReturnFalsePattern() {
        assertFalse(Validations.emailMatchesPattern("testexample.com"));
    }

    @Test
    void emailPatternMatches_emailWithoutEmailDomainShouldReturnFalsePattern() {
        assertFalse(Validations.emailMatchesPattern("test@"));
    }

    @Test
    void emailPatternMatches_emailWithoutUsernameShouldReturnFalsePattern() {
        assertFalse(Validations.emailMatchesPattern("@example.com"));
    }

    @Test
    void emailPatternMatches_emailWithSpacesShouldReturnFalsePattern() {
        assertFalse(Validations.emailMatchesPattern("test @example.com"));
    }

    @Test
    void emailPatternMatches_validEmailShouldReturnTruePattern() {
        assertTrue(Validations.emailMatchesPattern("test@example.com"));
    }
}