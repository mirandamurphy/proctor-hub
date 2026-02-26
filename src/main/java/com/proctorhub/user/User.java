package com.proctorhub.user;

import com.proctorhub.exceptions.InvalidCredentialsException;
import com.proctorhub.exceptions.UnverifiedAccountException;

/**
 * @author Miranda
 */

public abstract class User {

    private int institutionID;


    public int getInstitutionID(){
        return institutionID;
    }

}




//    Credentials credentials;

//    boolean isVerified;

//    /**
//     * Checks if user has verified their account and verifies their password
//     *
//     * @param enteredPassword password user has entered at login
//     * @throws UnverifiedAccountException if user has not verified their account
//     * @throws InvalidCredentialsException if the user has entered an incorrect password
//     *
//     * TODO: Need to determine how the web app remembers a user successfully logged in
//     *
//     */
//    void login(String enteredPassword) throws UnverifiedAccountException, InvalidCredentialsException {
//        if(!isVerified){
//            throw new UnverifiedAccountException("Account is not verified");
//        } else {
//            if (!credentials.verifyPassword(enteredPassword)) {
//                throw new InvalidCredentialsException("Password is not correct");
//                //potentially add an else statement or other logic for TODO
//            }
//        }
//    }
//
//    void logout(){
//        //something to allow user to logout
//    }
//
//}
