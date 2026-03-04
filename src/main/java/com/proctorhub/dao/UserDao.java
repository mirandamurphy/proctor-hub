package com.proctorhub.dao;

import com.proctorhub.beans.User;
import com.proctorhub.util.DBConnection;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class UserDao {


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
    }


    public static boolean doesEmailExist(String email){
        try {
            Connection connection = DBConnection.getConnectionToDatabase();
            final String VALIDATE_EMAIL_QUERY = "SELECT COUNT(*) FROM user WHERE email = ?";
            PreparedStatement statement = connection.prepareStatement(VALIDATE_EMAIL_QUERY);
            statement.setString(1, email);

            ResultSet resultSet = statement.executeQuery();

            // if there is a match
            if(resultSet.next()){
                return true;
            }

        } catch (ClassNotFoundException exception){
            exception.printStackTrace();
        } catch (SQLException exception){
            exception.printStackTrace();
        }

        // if there is not a match
        return false;
    }

    public static boolean verifyUserAccount(String email){
        try{
            Connection connection = DBConnection.getConnectionToDatabase();
            final String VERIFY_USER_QUERY = "UPDATE user SET verified_status = 1 WHERE EMAIL = ?";
            PreparedStatement statement = connection.prepareStatement(VERIFY_USER_QUERY);
            statement.setString(1, email);
            ResultSet resultSet = statement.executeQuery();

            if(resultSet.next()){
                return true;
            }
        } catch(ClassNotFoundException exception){
            exception.printStackTrace();
        } catch (SQLException exception) {
            throw new RuntimeException(exception);
        }

        return false;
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





