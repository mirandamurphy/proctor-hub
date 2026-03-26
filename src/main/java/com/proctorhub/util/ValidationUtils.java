package com.proctorhub.util;

import java.util.regex.Pattern;

/**
 * This class handles general user registration and login validations
 * @author Miranda
 */
public class ValidationUtils {

    public static boolean isPasswordNullOrEmpty(String str) {
        return (str == null || str.trim().isEmpty());
    }

    public static boolean isNameNullOrEmpty(String str){
        return str == null || str.trim().isEmpty();
    }

    public static boolean doPasswordsMatch(String password, String confirmPassword){
        return !isPasswordNullOrEmpty(password) && password.equals(confirmPassword);
   }

   public static boolean emailPatternMatches(String email){
        if(email == null){
            return false;
        }
       String regexPattern = "^[^\\s@]+@[^\\s@]+$";
       return Pattern.compile(regexPattern).matcher(email).matches();
   }
}
