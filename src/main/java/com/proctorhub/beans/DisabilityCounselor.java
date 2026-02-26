package com.proctorhub.beans;

public class DisabilityCounselor extends User {

    public boolean isValidDisabilityCounselor(){
        return (getInstId() != null);
    }
}
