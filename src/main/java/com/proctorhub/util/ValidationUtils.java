package com.proctorhub.util;

import java.util.regex.Pattern;

/**
 * @author Miranda
 */
public class ValidationUtils {

    // returns true if password is null or empty
    public static boolean isPasswordNullOrEmpty(String str) {
        return (str == null || str.trim().isEmpty());
    }

    // returns true if passwords entered at reg are !null or empty and they match
    public static boolean passwordsMatch(String password, String confirmPassword){
        return !isPasswordNullOrEmpty(password) && password.equals(confirmPassword);
   }

   // validates email contains an '@'
   public static boolean emailPatternMatches(String email){
       String regexPattern = "^(.+)@(\\S+)$";
       return Pattern.compile(regexPattern).matcher(email).matches();
   }


//    /**
//     * Ad
//     * @param institutionId
//     * @return
//     */
//   // MIGHT ADD TO SEPARATE CLASS
//    public static int assignRoleById(String institutionId){
//        if(institutionId.matches("^100.*")) {
//            return 1; // admin
//        } else if (institutionId.matches("^200.*")) {
//            return 2; // disability counselor
//        } else if (institutionId.matches("^300.*")) {
//            return 3; // professor
//        } else if (institutionId.matches("^400.*")) {
//            return 4; // student
//        } else {
//            return 0; // dummy role_id do not enter in table
//        }
//    }

}
