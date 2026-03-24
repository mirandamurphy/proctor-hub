package com.proctorhub.beans;

/**
 * UserRole Entity
 * @author Miranda
 *
 */
public class UserRole {
    private String instId;
    private Role roleId;


    public UserRole(){}
    public UserRole(String instId){}

    public UserRole(String instId, Role roleId){
        this.instId = instId;
        this.roleId = roleId;
    }

    public String getInstId() {
        return instId;
    }
    public int getRoleId() {
        return roleId.getRoleId();
    }

    public void setInstId(String instId) {
        this.instId = instId;
    }
    public void setRoleId(Role roleId) {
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
