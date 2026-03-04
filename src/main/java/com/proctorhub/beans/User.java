package com.proctorhub.beans;

import com.proctorhub.dao.LoginDao;
import com.proctorhub.dao.UserRoleDao;



/**
 * @author Miranda
 * Bean to represent User Entity]
 * Interface between login.jsp and LoginDao
 *
 */

public class User {
    // PK in database
    private int userId;
    // Institution id: Student #, Professor #, etc.
    private String institutionId;
    private String email;
    private String password;
    private boolean verifiedStatus = false;
    private LoginDao loginDao = new LoginDao();
    private UserRole userRole;
    private UserRoleDao userRoleDao;

    public User (){
        
    }

    public User(String email, String password, String institutionId) {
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

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public boolean getVerifiedStatus() {
        return verifiedStatus;
    }

    public void setVerifiedStatus(boolean verifiedStatus) {
        this.verifiedStatus = verifiedStatus;
    }

    public void setUserRole(UserRole userRole){
        // assigns user role to what is saved in the database
        // to be called at registration
        this.userRole = userRoleDao.getRoleByInstitutionId(institutionId);
    }

    public UserRole getUserRole(){
        return userRole;
    }

}
