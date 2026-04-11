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
    void doPasswordsMatch_nullPasswordsThatMatchShouldReturnFalse() {
        assertFalse(Validations.doPasswordsMatch(null, null));
    }

    @Test
    void doPasswordsMatch_emptyPasswordsThatMatchShouldReturnFalse() {
        assertFalse(Validations.doPasswordsMatch("", ""));
    }

    @Test
     void doPasswordsMatch_emptyPasswordsWithSpacesThatMatchShouldReturnFalse() {
        assertFalse(Validations.doPasswordsMatch("  ", "  "));
    }

    @Test
    void doPasswordsMatch_validPasswordsThatMatchShouldReturnTrue() {
        assertTrue(Validations.doPasswordsMatch("password", "password"));
    }

    @Test
    void emailPatternMatches_emptyEmailShouldReturnFalse() {
        assertFalse(Validations.emailPatternMatches(""));
    }

    @Test
    void emailPatternMatches_nullEmailShouldReturnFalse() {
        assertFalse(Validations.emailPatternMatches(null));
    }

    @Test
    void emailPatternMatches_emailWithoutAtSignShouldReturnFalse() {
        assertFalse(Validations.emailPatternMatches("testexample.com"));
    }

    @Test
    void emailPatternMatches_emailWithoutEmailDomainShouldReturnFalse() {
        assertFalse(Validations.emailPatternMatches("test@"));
    }

    @Test
    void emailPatternMatches_emailWithoutUsernameShouldReturnFalse() {
        assertFalse(Validations.emailPatternMatches("@example.com"));
    }

    @Test
    void emailPatternMatches_emailWithSpacesShouldReturnFalse() {
        assertFalse(Validations.emailPatternMatches("test @example.com"));
    }

    @Test
    void emailPatternMatches_validEmailShouldReturnTrue() {
        assertTrue(Validations.emailPatternMatches("test@example.com"));
    }
}