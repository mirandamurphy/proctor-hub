package com.proctorhub.dao;

import com.proctorhub.beans.User;
import com.proctorhub.exceptions.DataAccessException;
import com.proctorhub.exceptions.DataInsertException;
import com.proctorhub.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


/**
 * @author Miranda
 */

public class UserDao {

    /**
     * This method creates a new user record
     *
     * @param user
     * @throws DataInsertException
     */

    public void createUser(User user) throws DataInsertException {
        final String INSERT_USER_QUERY = "INSERT INTO USER(email, password, role_id, institution_id) values (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(INSERT_USER_QUERY)) {

            statement.setString(1, user.getEmail());
            statement.setString(2, user.getPassword());
            statement.setInt(3, user.getUserRole().getRoleId());
            statement.setString(4, user.getUserRole().getInstitutionId());

            statement.executeQuery();
        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataInsertException("Error creating user", exception);
        }
    }

    /**
     * This method checks if the email entered at registration is already associated with another account
     *
     * @param email
     * @return
     * @throws DataAccessException
     */

    public boolean doesEmailExist(String email) throws DataAccessException {
        final String VALIDATE_EMAIL_QUERY = "SELECT COUNT(*) FROM user WHERE email = ?";
        try (Connection connection = DBConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(VALIDATE_EMAIL_QUERY)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                // if there is a match
                if (resultSet.next()) {
                    return true;
                }
            }
            return false;
        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataAccessException("Error accessing email column in user table", exception);
        }
    }

    /**
     * This method updates the verification status of a user account
     * @param email
     * @return
     * @throws DataInsertException
     */

    public boolean verifyUserAccount(String email) throws DataInsertException {
        User user = null;
        final String VERIFY_USER_QUERY = "UPDATE user SET verified_status = 1 WHERE EMAIL = ?";
        try (Connection connection = DBConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(VERIFY_USER_QUERY)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    user.setVerifiedStatus(true);
                }
            }
            return user.getVerifiedStatus();
        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataInsertException("Error updating user verified status", exception);
        }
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





