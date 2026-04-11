package com.proctorhub.model;


public class UserBuilder {

    String instId;
    String email;
    String passwordHash;
    boolean verifiedStatus = false;
    String firstName;
    String lastName;
    int roleId;

    public UserBuilder addInstId(String instId){
        this.instId = instId;
        return this;
    }

    public UserBuilder addEmail(String email){
        this.email = email;
        return this;
    }

    public UserBuilder addPasswordHash(String passwordHash){
        this.passwordHash = passwordHash;
        return this;
    }

    public UserBuilder addVerifiedStatus(boolean verifiedStatus){
        this.verifiedStatus = verifiedStatus;
        return this;
    }

    public UserBuilder addFirstName(String firstName){
        this.firstName = firstName;
        return this;
    }

    public UserBuilder addLastName(String lastName){
        this.lastName = lastName;
        return this;
    }

    public UserBuilder addRoleId(int roleId){
        this.roleId = roleId;
        return this;
    }

    public User build(){
        return new User(this);
    }

}
