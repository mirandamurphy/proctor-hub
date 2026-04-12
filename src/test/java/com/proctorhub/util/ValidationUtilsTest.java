package com.proctorhub.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidationUtilsTest {

    @Test
    void isPasswordNullOrEmpty_nullShouldReturnTrue() {
        assertTrue(ValidationUtils.isPasswordNullOrEmpty(null));
    }

    @Test
    void isPasswordNullOrEmpty_emptyShouldReturnTrue() {
        assertTrue(ValidationUtils.isPasswordNullOrEmpty(""));
    }

    @Test
    void isPasswordNullOrEmpty_spacesShouldReturnTrue() {
        assertTrue(ValidationUtils.isPasswordNullOrEmpty("   "));
    }

    @Test
    void isPasswordNullOrEmpty_validPasswordShouldReturnFalse() {
        assertFalse(ValidationUtils.isPasswordNullOrEmpty("password"));
    }

    @Test
    void isPasswordNullOrEmpty_validPasswordWithSpacesShouldReturnFalse() {
        assertFalse(ValidationUtils.isPasswordNullOrEmpty("   password   "));
    }

    @Test
    void isNameNullOrEmpty_nullShouldReturnTrue() {
        assertTrue(ValidationUtils.isNameNullOrEmpty(null));
    }

    @Test
    void isNameNullOrEmpty_emptyShouldReturnTrue() {
        assertTrue(ValidationUtils.isNameNullOrEmpty(""));
    }

    @Test
    void isNameNullOrEmpty_spacesShouldReturnTrue() {
        assertTrue(ValidationUtils.isNameNullOrEmpty("     "));
    }

    @Test
    void isNameNullOrEmpty_validNameShouldReturnFalse() {
        assertFalse(ValidationUtils.isNameNullOrEmpty("Taylor"));
    }

    @Test
    void isNameNullOrEmpty_validNameWithSpacesShouldReturnFalse() {
        assertFalse(ValidationUtils.isNameNullOrEmpty("  Taylor   "));
    }

    @Test
    void NULL_passwordsThatMatchShouldReturnFalse() {
        assertFalse(ValidationUtils.doPasswordsMatch(null, null));
    }

    @Test
    void EMPTY_passwordsThatMatchShouldReturnFalse() {
        assertFalse(ValidationUtils.doPasswordsMatch("", ""));
    }

    @Test
     void passwordsWithSpacesThatMatchShouldReturnFalse() {
        assertFalse(ValidationUtils.doPasswordsMatch("  ", "  "));
    }

    @Test
    void passwordsThatMatchShouldReturnTrue() {
        assertTrue(ValidationUtils.doPasswordsMatch("password", "password"));
    }

    @Test
    void emailPatternMatches_emptyEmailShouldReturnFalsePattern() {
        assertFalse(ValidationUtils.emailMatchesPattern(""));
    }

    @Test
    void emailPatternMatches_nullEmailShouldReturnFalsePattern() {
        assertFalse(ValidationUtils.emailMatchesPattern(null));
    }

    @Test
    void emailPatternMatches_emailWithoutAtSignShouldReturnFalsePattern() {
        assertFalse(ValidationUtils.emailMatchesPattern("testexample.com"));
    }

    @Test
    void emailPatternMatches_emailWithoutEmailDomainShouldReturnFalsePattern() {
        assertFalse(ValidationUtils.emailMatchesPattern("test@"));
    }

    @Test
    void emailPatternMatches_emailWithoutUsernameShouldReturnFalsePattern() {
        assertFalse(ValidationUtils.emailMatchesPattern("@example.com"));
    }

    @Test
    void emailPatternMatches_emailWithSpacesShouldReturnFalsePattern() {
        assertFalse(ValidationUtils.emailMatchesPattern("test @example.com"));
    }

    @Test
    void emailPatternMatches_validEmailShouldReturnTruePattern() {
        assertTrue(ValidationUtils.emailMatchesPattern("test@example.com"));
    }
}