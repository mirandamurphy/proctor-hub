package com.proctorhub.model;

import java.io.Serializable;


/**
 * User Entity
 * @author Miranda
 */

public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String instId;
    private String email;
    private String passwordHash;
    private boolean verifiedStatus;
    private final String firstName;
    private final String lastName;
    private final int roleId;



   private User (UserBuilder builder){
       this.instId = builder.instId;
       this.email = builder.email;
       this.passwordHash = builder.passwordHash;
       this.verifiedStatus = builder.verifiedStatus;
       this.firstName = builder.firstName;
       this.lastName = builder.lastName;
       this.roleId = builder.roleId;
    }

    public static class UserBuilder {

        private String instId;
        private String email;
        private String passwordHash;
        private boolean verifiedStatus = false;
        private String firstName;
        private String lastName;
        private int roleId;

        public UserBuilder instId(String instId){
            this.instId = instId;
            return this;
        }

        public UserBuilder email(String email){
            this.email = email;
            return this;
        }

        public UserBuilder passwordHash(String passwordHash){
            this.passwordHash = passwordHash;
            return this;
        }

        public UserBuilder verifiedStatus(boolean verifiedStatus){
            this.verifiedStatus = verifiedStatus;
            return this;
        }

        public UserBuilder firstName(String firstName){
            this.firstName = firstName;
            return this;
        }

        public UserBuilder lastName(String lastName){
            this.lastName = lastName;
            return this;
        }

        public UserBuilder roleId(int roleId){
            this.roleId = roleId;
            return this;
        }

        public User build(){
            if(instId == null || email == null || passwordHash == null || firstName == null || lastName == null) {
                throw new IllegalStateException("Missing required user fields");
            }
            return new User(this);
        }

    }

    public String getInstId() {
        return instId;
    }
    public String getEmail() {
        return email;
    }
    public String getPasswordHash() {
        return passwordHash;
    }
    public boolean getVerifiedStatus() {
        return verifiedStatus;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public int getRoleId() {
        return roleId;
    }


    public void setEmail(String email) {this.email = email; }



    @Override
    public String toString() {
        return "User{" +
                ", instId='" + instId + '\'' +
                ", email='" + email + '\'' +
                ", verifiedStatus=" + verifiedStatus +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", roleId=" + roleId +
                '}';
    }

}
