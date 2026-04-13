package com.proctorhub.util;

import java.util.regex.Pattern;

/**
 * Handles general user input validations
 */
public class ValidationUtils {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^\\s@]+@[^\\s@]+$");

    /**
     * Validates that the given email is non-null and matches a basic email pattern.
     *
     * @param email the email to validate
     * @return true if the email is valid, false otherwise
     */
    public static boolean isValidEmail(String email){
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * Checks if the given name is null or empty after trimming.
     *
     * @param name the name to check
     * @return true if null or empty, false otherwise
     */
    public static boolean isNameNullOrEmpty(String name){
        return name == null || name.trim().isEmpty();
    }

    /**
     * Checks if the given password is null or empty after trimming.
     *
     * @param password the password to check
     * @return true if null or empty, false otherwise
     */
    public static boolean isPasswordNullOrEmpty(String password) {
        return (password == null || password.trim().isEmpty());
    }

    /**
     * Validates that the password and confirm password match.
     *
     * @param password the original password
     * @param confirmPassword the confirm password
     * @return true if both passwords match and are non-empty, false otherwise
     */
    public static boolean passwordsMatch(String password, String confirmPassword){
        return !isPasswordNullOrEmpty(password) && password.equals(confirmPassword);
    }
}
