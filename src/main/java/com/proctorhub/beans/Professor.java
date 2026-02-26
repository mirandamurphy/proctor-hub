package com.proctorhub.beans;

/**
 * Bean to represent Professor Entity
 * @author Miranda
 */
public class Professor extends User {
    private String inst_id;

    public String getInst_id(){
        return inst_id;
    }

    public void setInst_id(String inst_id) {
        this.inst_id = inst_id;
    }
}
