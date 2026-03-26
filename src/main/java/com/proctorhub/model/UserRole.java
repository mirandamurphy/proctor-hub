package com.proctorhub.model;

/**
 * user_role entity
 * Admin can add inst ids and assign them to roles
 * To allow new users to create accounts
 * @author Miranda
 *
 */
public class UserRole {
    private String instId;
    private int roleId;


    public UserRole(){}


    public UserRole(String instId, int roleId){
        this.instId = instId;
        this.roleId = roleId;
    }


    public String getInstId() {
        return instId;
    }

    public int getRoleId(){
        return roleId;
    }


    public void setInstId(String instId) {
        this.instId = instId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    @Override
    public String toString() {
        return "UserRole{" +
                "instId='" + instId + '\'' +
                ", roleId=" + roleId +
                '}';
    }
}
