package com.proctorhub.beans;

/**
 * UserRole Entity
 * @author Miranda
 *
 */
public class UserRole {
    private String instId;
    private Role role;


    public UserRole(){}


    public UserRole(String instId, Role role){
        this.instId = instId;
        this.role = role;
    }

    public String getInstId() {
        return instId;
    }
    public Role getRole() {
        return role;
    }
    public int getRoleId(){
        return role.getRoleId();
    }

    public void setInstId(String instId) {
        this.instId = instId;
    }
    public void setRole(Role role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "UserRole{" +
                "instId='" + instId + '\'' +
                ", role=" + role +
                '}';
    }
}
