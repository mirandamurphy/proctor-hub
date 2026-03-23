package com.proctorhub.dao;

import com.proctorhub.beans.User;
import com.proctorhub.exceptions.DataAccessException;
import com.proctorhub.exceptions.DataInsertException;
import com.proctorhub.data.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


/**
 * @author Miranda
 * TODO: Read all Users, Read 1 user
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

        try (Connection connection = MySQLConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(INSERT_USER_QUERY)) {

            statement.setString(1, user.getEmail());
            statement.setString(2, user.getPassword());
            statement.setInt(3, user.getUserRole().getRoleId());
            statement.setString(4, user.getUserRole().getInstitutionId());

            int rowsAffected = statement.executeUpdate();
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
        try (Connection connection = MySQLConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(VALIDATE_EMAIL_QUERY)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                   return resultSet.getInt(1) > 0;
                }
            }
            return false;
        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataAccessException("Error accessing email column in user table", exception);
        }
    }

    /**
     * This method updates the verification status of a user account
     *
     * @param email
     * @return
     * @throws DataInsertException
     */

    public boolean verifyUserAccount(String email) throws DataInsertException {
        final String VERIFY_USER_QUERY = "UPDATE user SET verified_status = 1 WHERE EMAIL = ?";
        try (Connection connection = MySQLConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(VERIFY_USER_QUERY)) {

            statement.setString(1, email);

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataInsertException("Error updating user verified status", exception);
        }
    }

    public User getUserByEmail(String email) throws DataAccessException {
        final String GET_USER_QUERY = "SELECT email, password , verified_status FROM user WHERE email = ? ";
        try (Connection connection = MySQLConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(GET_USER_QUERY)) {
            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    User user = new User(
                            resultSet.getString("email"),
                            resultSet.getString("password"),
                            resultSet.getInt("verified_status")
                    );
                    return user;
                }
            }
        } catch (ClassNotFoundException | SQLException exception){
            throw new DataAccessException("Error getting user by email", exception);
        }
        return null;
    }


}





