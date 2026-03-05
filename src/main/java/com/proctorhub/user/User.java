package com.proctorhub.user;

import java.io.Serializable;

/**
 * Simple data class representing a user profile. Fields here are intentionally
 * minimal; you can extend as needed for roles, preferences, institution IDs
 * etc.
 */
public class User implements Serializable {

    private String username;
    private String password;          // in a real app this would be hashed
    private String firstName;
    private String lastName;
    private String email;

    public User() {
    }

    public User(String username, String password, String firstName, String lastName, String email) {
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Basic login method that verifies the entered password. In a real app,
     * this might involve hashing, verification tokens, etc. For now, assumes
     * all users are verified.
     */
    public void login(String enteredPassword) throws com.proctorhub.exceptions.InvalidCredentialsException {
        if (enteredPassword == null || !enteredPassword.equals(this.password)) {
            throw new com.proctorhub.exceptions.InvalidCredentialsException("Password is not correct");
        }
    }
}
