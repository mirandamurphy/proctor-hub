package com.proctorhub.beans;

/**
 * User Entity
 * @author Miranda
 */

public class User {

    private int userId;
    private String email;
    private String password;
    private String institutionId;
    private boolean verifiedStatus;
    private UserRole userRole;


    public User (){}

    // User registered but email verification not completed
    public User(String email, String password, String institutionId) {
        this.email = email;
        this.password = password;
        this.institutionId = institutionId;
        this.verifiedStatus = false;
    }

    public User(String email, String password, int verifiedStatus) {

    }

    public User(String email, String password) {
    }

    public int getUserId() {
        return userId;
    }
    public String getInstitutionId() {
        return institutionId;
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
    public UserRole getUserRole(){
        return userRole;
    }

    public void setEmail(String email) {this.email = email; }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setVerifiedStatus(boolean verifiedStatus) {
        this.verifiedStatus = verifiedStatus;
    }
    public void setUserRole(UserRole userRole){
        this.userRole = userRole;
    }

}
