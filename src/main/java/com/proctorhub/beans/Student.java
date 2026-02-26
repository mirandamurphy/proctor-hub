package com.proctorhub.beans;

/**
 * Bean to represent Student Entity
 * @author Miranda
 */
public class Student extends User {

    public boolean isValidStudent(){
        return (getInstId() != null);
    }

}
