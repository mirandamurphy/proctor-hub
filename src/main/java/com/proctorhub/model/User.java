package com.proctorhub.model;



import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * User Entity
 * @author Miranda
 */

public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private int userId;
    private String instId;
    private String email;
    private String passwordHash;
    private boolean verifiedStatus;
    private String firstName;
    private String lastName;
    private int roleId;
    private LocalDateTime createdAt; // MySQL adds timestamp



    public User (){}


    // create new user
    public User(String email, String passwordHash, int roleId, String instId, String firstName, String lastName ) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.verifiedStatus = false;
        this.roleId = roleId;
        this.instId = instId;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // user login
    public User(String email, String passwordHash, boolean verifiedStatus, int roleId, String instId,  String firstName, String lastName) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.verifiedStatus = verifiedStatus;
        this.roleId = roleId;
        this.instId = instId;
        this.firstName = firstName;
        this.lastName = lastName;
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
    public int getRoleId() {
        return roleId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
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

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", instId='" + instId + '\'' +
                ", email='" + email + '\'' +
                ", passwordHash='" + passwordHash + '\'' +
                ", verifiedStatus=" + verifiedStatus +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", roleId=" + roleId +
                ", createdAt=" + createdAt +
                '}';
    }
}
