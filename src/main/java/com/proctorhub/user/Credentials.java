package com.proctorhub.user;

import java.util.ArrayList;
import java.util.List;

/**
 * User credentials class
 * @param
 *
 */
public class Credentials {
    private String username;
    //password will need to be changed be more secure
    private String password;





    public Credentials(){

    }

    /**
     * login() will call this method
     * verifies that the password entered by the user == password saved to their account
     * allows the password to not be exposed
     * @param enteredPassword the password the user entered
     * @return true if the enteredPassword equals saved password
     *
     */
    public boolean verifyPassword(String enteredPassword){
        if(!(enteredPassword == null)) {
        return enteredPassword.equals(this.password);
    }

    /**
     * Checks that an email entered contains the @ symbol and a valid domain
     *
     * @param enteredEmail
     * @return
     */
    public boolean validateEmail(String enteredEmail){
        char symbol;
        if(!enteredEmail.contains('@')

    }

    public void setPassword(String password) {
        this.password = password;
    }

    //getter to display username on user profile
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }



    
}
