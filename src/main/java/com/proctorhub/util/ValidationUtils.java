package com.proctorhub.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.regex.Pattern;

/**
 * @author Miranda
 */
public class ValidationUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(ValidationUtils.class);


    public static boolean isPasswordNullOrEmpty(String str) {
        return (str == null || str.trim().isEmpty());
    }

    public static boolean isNameNullOrEmpty(String str){
        return str == null || str.trim().isEmpty();
    }



    public static boolean doPasswordsMatch(String password, String confirmPassword){
        return !isPasswordNullOrEmpty(password) && password.equals(confirmPassword);
   }

   // validates email contains an '@'
   public static boolean emailPatternMatches(String email){
        if(email == null){
            return false;
        }
       String regexPattern = "^[^\\s@]+@[^\\s@]+$";
       return Pattern.compile(regexPattern).matcher(email).matches();
   }



}
