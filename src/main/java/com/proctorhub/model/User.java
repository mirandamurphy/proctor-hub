package com.proctorhub.model;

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
    private Role role;
    private UserRole userRole;


    public User (){}

    // User submitted registration but email verification not completed
    public User(String email, String password, UserRole userRole) {
        this.email = email;
        this.password = password;
        this.userRole = userRole;
        this.verifiedStatus = false;
    }

    public User(String email, String firstName, String lastName, String password) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.password = password;
        this.verifiedStatus = false;
    }


    public int getUserId() {
        return userId;
    }
    public String getEmail() {
        return email;
    }
    public String getPasswordHash() {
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
    public Role getRole() {
        return role;
    }
    public UserRole getUserRole() {
        return userRole;
    }
    public int getRoleId(){
        return role.getRoleId();
    }
    public String getInstId(){
        return userRole.getInstId();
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
    public void setRole(Role role) {
        this.role = role;
    }
    public void setUserRole(UserRole userRole) {
        this.userRole = userRole;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", verifiedStatus=" + verifiedStatus +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", role=" + role +
                ", userRole=" + userRole +
                '}';
    }
}
