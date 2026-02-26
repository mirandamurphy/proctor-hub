package com.proctorhub.beans;

/**
 * Bean to represent Student Entity
 * @author Miranda
 */
public class Student extends User {
    private String firstName;
    private String lastName;

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
