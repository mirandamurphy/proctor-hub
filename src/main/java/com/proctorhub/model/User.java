package com.proctorhub.model;


/**
 * User Entity
 * @author Miranda
 */

public class User {

    private int userId;
    private String instId;
    private String email;
    private String passwordHash;
    private boolean verifiedStatus;
    private String firstName;
    private String lastName;
    private int roleId;


    public User (){}

    // User submitted registration but email verification not completed
    public User(String instId, String email, String firstName, String lastName, String passwordHash,  int roleId) {
        this.instId = instId;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.passwordHash = passwordHash;
        this.roleId = roleId;
        this.verifiedStatus = false;
    }

//    public User(String email, String firstName, String lastName, String passwordHash) {
//        this.email = email;
//        this.firstName = firstName;
//        this.lastName = lastName;
//        this.passwordHash = passwordHash;
//        this.verifiedStatus = false;
//    }

    public User(String email, String passwordHash, boolean verifiedStatus) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.verifiedStatus = verifiedStatus;
    }

    public int getUserId() {
        return userId;
    }
    public String getInstId() {
        return instId;
    }
    public String getEmail() {
        return email;
    }
    public String getPasswordHash() {
        return passwordHash;
    }
    public boolean getVerifiedStatus() {
        return verifiedStatus;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public boolean isVerifiedStatus() {
        return verifiedStatus;
    }
    public int getRoleId() {
        return roleId;
    }

    public void setInstId(String instId) {
        this.instId = instId;
    }
    public void setEmail(String email) {this.email = email; }
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    public void setVerifiedStatus(boolean verifiedStatus) {
        this.verifiedStatus = verifiedStatus;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", instId='" + instId + '\'' +
                ", email='" + email + '\'' +
                ", verifiedStatus=" + verifiedStatus +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", roleId=" + roleId +
                '}';
    }
}
