package com.proctorhub.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InputValidationsTest {

    @Test
    void isPasswordNullOrEmpty_nullShouldReturnTrue() {
        assertTrue(InputValidations.isPasswordNullOrEmpty(null));
    }

    @Test
    void isPasswordNullOrEmpty_emptyShouldReturnTrue() {
        assertTrue(InputValidations.isPasswordNullOrEmpty(""));
    }

    @Test
    void isPasswordNullOrEmpty_spacesShouldReturnTrue() {
        assertTrue(InputValidations.isPasswordNullOrEmpty("   "));
    }

    @Test
    void isPasswordNullOrEmpty_validPasswordShouldReturnFalse() {
        assertFalse(InputValidations.isPasswordNullOrEmpty("password"));
    }

    @Test
    void isPasswordNullOrEmpty_validPasswordWithSpacesShouldReturnFalse() {
        assertFalse(InputValidations.isPasswordNullOrEmpty("   password   "));
    }

    @Test
    void isNameNullOrEmpty_nullShouldReturnTrue() {
        assertTrue(InputValidations.isNameNullOrEmpty(null));
    }

    @Test
    void isNameNullOrEmpty_emptyShouldReturnTrue() {
        assertTrue(InputValidations.isNameNullOrEmpty(""));
    }

    @Test
    void isNameNullOrEmpty_spacesShouldReturnTrue() {
        assertTrue(InputValidations.isNameNullOrEmpty("     "));
    }

    @Test
    void isNameNullOrEmpty_validNameShouldReturnFalse() {
        assertFalse(InputValidations.isNameNullOrEmpty("Taylor"));
    }

    @Test
    void isNameNullOrEmpty_validNameWithSpacesShouldReturnFalse() {
        assertFalse(InputValidations.isNameNullOrEmpty("  Taylor   "));
    }

    @Test
    void NULL_passwordsThatMatchShouldReturnFalse() {
        assertFalse(InputValidations.passwordsMatch(null, null));
    }

    @Test
    void EMPTY_passwordsThatMatchShouldReturnFalse() {
        assertFalse(InputValidations.passwordsMatch("", ""));
    }

    @Test
     void passwordsWithSpacesThatMatchShouldReturnFalse() {
        assertFalse(InputValidations.passwordsMatch("  ", "  "));
    }

    @Test
    void passwordsThatMatchShouldReturnTrue() {
        assertTrue(InputValidations.passwordsMatch("password", "password"));
    }

    @Test
    void emailPatternMatches_emptyEmailShouldReturnFalsePattern() {
        assertFalse(InputValidations.emailMatchesPattern(""));
    }

    @Test
    void emailPatternMatches_nullEmailShouldReturnFalsePattern() {
        assertFalse(InputValidations.emailMatchesPattern(null));
    }

    @Test
    void emailPatternMatches_emailWithoutAtSignShouldReturnFalsePattern() {
        assertFalse(InputValidations.emailMatchesPattern("testexample.com"));
    }

    @Test
    void emailPatternMatches_emailWithoutEmailDomainShouldReturnFalsePattern() {
        assertFalse(InputValidations.emailMatchesPattern("test@"));
    }

    @Test
    void emailPatternMatches_emailWithoutUsernameShouldReturnFalsePattern() {
        assertFalse(InputValidations.emailMatchesPattern("@example.com"));
    }

    @Test
    void emailPatternMatches_emailWithSpacesShouldReturnFalsePattern() {
        assertFalse(InputValidations.emailMatchesPattern("test @example.com"));
    }

    @Test
    void emailPatternMatches_validEmailShouldReturnTruePattern() {
        assertTrue(InputValidations.emailMatchesPattern("test@example.com"));
    }
}