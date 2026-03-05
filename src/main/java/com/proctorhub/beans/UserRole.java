package com.proctorhub.beans;

/**
 * Represents institution_role
 */
public class UserRole {
    private String institutionId;
    Role role;

    private int roleId = role.getRoleId();
    private String roleName = role.getRoleName();

    public UserRole(String institutionId, int roleId, String roleName){
        this.institutionId = institutionId;
        this.roleId = roleId;
        this.roleName = roleName;
    }

    public UserRole(String institutionId){
    }

    public UserRole(){}

    public String getInstitutionId() {
        return institutionId;
    }

    public int getRoleId() {
        return roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setInstitutionId(String institutionId) {
        this.institutionId = institutionId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
}
