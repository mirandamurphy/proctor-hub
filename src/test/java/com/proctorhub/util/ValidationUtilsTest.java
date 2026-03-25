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
    void doPasswordsMatch_nullPasswordsThatMatchShouldReturnFalse() {
        assertFalse(ValidationUtils.doPasswordsMatch(null, null));
    }

    @Test
    void doPasswordsMatch_emptyPasswordsThatMatchShouldReturnFalse() {
        assertFalse(ValidationUtils.doPasswordsMatch("", ""));
    }

    @Test
    void doPasswordsMatch_emptyPasswordsWithSpacesThatMatchShouldReturnFalse() {
        assertFalse(ValidationUtils.doPasswordsMatch("  ", "  "));
    }

    @Test
    void doPasswordsMatch_validPasswordsThatMatchShouldReturnTrue() {
        assertFalse(ValidationUtils.doPasswordsMatch("password", "password"));
    }

    @Test
    void emailPatternMatches_emptyEmailShouldReturnFalse() {
        assertFalse(ValidationUtils.emailPatternMatches(""));
    }

    @Test
    void emailPatternMatches_nullEmailShouldReturnFalse() {
        assertFalse(ValidationUtils.emailPatternMatches(null));
    }

    @Test
    void emailPatternMatches_emailWithoutAtSignShouldReturnFalse() {
        assertFalse(ValidationUtils.emailPatternMatches("testexample.com"));
    }

    @Test
    void emailPatternMatches_emailWithoutEmailDomainShouldReturnFalse() {
        assertFalse(ValidationUtils.emailPatternMatches("test@"));
    }

    @Test
    void emailPatternMatches_emailWithoutUsernameShouldReturnFalse() {
        assertFalse(ValidationUtils.emailPatternMatches("@example.com"));
    }

    @Test
    void emailPatternMatches_emailWithSpacesShouldReturnFalse() {
        assertFalse(ValidationUtils.emailPatternMatches("test @example.com"));
    }

    @Test
    void emailPatternMatches_validEmailShouldReturnTrue() {
        assertTrue(ValidationUtils.emailPatternMatches("test@example.com"));
    }
}