package com.proctorhub.user;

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
        return enteredPassword.equals(this.password);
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
