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

    public String getInstitutionId() {
        return institutionId;
    }
}
