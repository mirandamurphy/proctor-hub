package com.proctorhub.beans;

/**
 * Represents institution_role
 */
public class InstitutionRole {
    private String institutionId;
    Role role;

    private int roleId = role.getRoleId();
    private String roleName = role.getRoleName();

    public InstitutionRole(String institutionId, int roleId, String roleName){
        this.institutionId = institutionId;
        this.roleId = roleId;
        this.roleName = roleName;
    }

    public void setInstitutionId(String institutionId){
        this.institutionId = institutionId;
    }

    public String getInstitutionId() {
        return institutionId;
    }
}
