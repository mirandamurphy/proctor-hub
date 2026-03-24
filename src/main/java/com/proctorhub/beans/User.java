package com.proctorhub.beans;

/**
 * User Entity
 * @author Miranda
 */

public class User {

    private int userId;
    private String email;
    private String password;
    private boolean verifiedStatus;
    private String firstName;
    private String lastName;
    private Role roleId;
    private UserRole instId;


    public User (){}

    // User submitted registration but email verification not completed
    public User(String email, String password, UserRole instId) {
        this.email = email;
        this.password = password;
        this.instId = instId;
        this.verifiedStatus = false;
    }

    public User(String email, String password, int verifiedStatus) {

    }

    public User(String email, String password) {
    }

    public int getUserId() {
        return userId;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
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
    public Role getRoleId() {
        return roleId;
    }
    public UserRole getInstId() {
        return instId;
    }

    public void setEmail(String email) {this.email = email; }
    public void setPassword(String password) {
        this.password = password;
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
    public void setRoleId(Role roleId) {
        this.roleId = roleId;
    }
    public void setInstId(UserRole instId) {
        this.instId = instId;
    }

    // for logging/debugging
    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", verifiedStatus=" + verifiedStatus +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", roleId=" + roleId +
                ", instId=" + instId +
                '}';
    }
}
