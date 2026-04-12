package com.proctorhub.util;

import java.util.regex.Pattern;

/**
 * This class handles general user registration and login validations
 * @author Miranda
 */
public class InputValidations {

    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+$");

    public static boolean isPasswordNullOrEmpty(String password) {
        return (password == null || password.trim().isEmpty());
    }

    public static boolean isNameNullOrEmpty(String name){
        return name == null || name.trim().isEmpty();
    }

    public static boolean passwordsMatch(String password, String confirmPassword){
        if(!isPasswordNullOrEmpty(password) && password.equals(confirmPassword)){
            confirmPassword = null;
            return true;
        }
       return false;
   }

   public static boolean emailMatchesPattern(String email){
       return email != null && EMAIL.matcher(email).matches();
   }
}
