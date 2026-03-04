package com.proctorhub.dao;

import com.proctorhub.beans.User;
import com.proctorhub.util.DBConnection;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class UserDao  {


    public void createUser(User user) {

        try {
            Connection connection = DBConnection.getConnectionToDatabase();
            final String INSERT_USER_QUERY = "INSERT INTO USER(email, password, role_id, institution_id) values (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(INSERT_USER_QUERY);
            statement.setString(1, user.getEmail());
            statement.setString(2, user.getPassword());
            statement.setInt(3, user.getUserRole().getRoleId());
            statement.setString(4, user.getUserRole().getInstitutionId());

            statement.executeQuery();
        } catch (SQLException exception) {
            exception.printStackTrace();
        } catch (Exception exception) {
            exception.printStackTrace();
        }
//    @Override
//    public Map<String, User> readUsers() {
//        User user = null;
//
//        try {
//            // get connection to database
//            // write SQL query to get all from users
//            // execute query, get ResultSet and return User info
//        } // catch exceptions
//        {
//            // print exceptions
//        }
//        // return users
//    }
//
//    @Override
//    public User readUser(String id) {
//        User user = null;
//
//        try {
//            // get connection to database
//            // write SQL query to get specific user by id
//            // execute query, get ResultSet and return User info
//        }
//        // catch exceptions
//        {
//            // print exceptions
//        }
//        // return users
    }





    @Override
    public void updateUser(User user) {

        try {
            // get connection to database
            // write SQL query to get the user, insert new records into table
            // prepare statement
            // execute query
        } // catch exceptions
        {
            // print exceptions
        }
    }

    @Override
    public void deleteLog(String id) {
        try {
            // get connection to database
            // write SQL query to get specific user by id
            // execute query, get ResultSet and return User info
        }   // catch exceptions
        {
            // print exceptions
        }
        // return users

    }
}

