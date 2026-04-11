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



   User (UserBuilder builder){
       this.instId = builder.instId;
       this.email = builder.email;
       this.passwordHash = builder.passwordHash;
       this.verifiedStatus = builder.verifiedStatus;
       this.firstName = builder.firstName;
       this.lastName = builder.lastName;
       this.roleId = builder.roleId;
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

    public void setEmail(String email) {this.email = email; }
    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }
    public void setVerifiedStatus(boolean verifiedStatus) {
        this.verifiedStatus = verifiedStatus;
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
                ", createdAt=" + createdAt +
                '}';
    }
}
