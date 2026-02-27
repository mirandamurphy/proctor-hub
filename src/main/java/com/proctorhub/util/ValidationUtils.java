package com.proctorhub.util;

import java.util.regex.Pattern;

public class ValidationUtils {

    // returns true if password is null or empty
    public static boolean isPasswordNullOrEmpty(String str) {
        return (str == null || str.trim().isEmpty());
    }

    // returns true if passwords entered at reg are !null or empty and they match
    public static boolean passwordsMatch(String password, String confirmPassword){
        return !isPasswordNullOrEmpty(password) && password.equals(confirmPassword)

   }

   // validates email contains an '@'
   public static boolean emailPatternMatches(String email){
       String regexPattern = "^(.+)@(\\S+)$";
       return Pattern.compile(regexPattern).matcher(email).matches();
   }

    // returns true if passwords entered at reg are !null or empty and they match
    public Bstatic hashIfPasswordsMatch(String password, String confirmPassword){
        //return !isPasswordNullOrEmpty(password) && password.equals(confirmPassword);
    }
}
