package com.proctorhub.beans;

import com.proctorhub.dao.LoginDao;

import java.util.List;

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
    private String instId;
    private String email;
    private String password_hash;
    private boolean verifiedStatus = false;
    private LoginDao loginDao = new LoginDao();
    private UserRole userRole;



    public int getUserId() {
        return userId;
    }

    public String getInstId() {
        return instId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword_hash(String password_hash) {
        this.password_hash = password_hash;
    }

    public String getPassword_hash() {
        return password_hash;
    }

    public boolean getVerifiedStatus() {
        return verifiedStatus;
    }

    public void setVerifiedStatus(boolean verifiedStatus) {
        this.verifiedStatus = verifiedStatus;
    }
}
