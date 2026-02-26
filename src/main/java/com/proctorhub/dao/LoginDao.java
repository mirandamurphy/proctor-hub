package com.proctorhub.dao;

import com.proctorhub.user.User;
import com.proctorhub.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Miranda
 */
public class LoginDao {

    // TODO: fix password to handle password hashing
    private static final String loginQuery = "SELECT * FROM USER WHERE email = ? AND password = ?";

    public boolean validateCredentials(String username, String passwordHash){


        // Get connection to db, execute login SQL query,
        //TODO: fix exceptions
        try{
            Connection dbConnection = DBConnection.getConnectionToDatabase();

            PreparedStatement statement = dbConnection.prepareStatement(loginQuery);

            // set parameters in SQL query to what user entered
            statement.setString(1, username);
            statement.setString(2, passwordHash);
            // execute query
            ResultSet resultSet = statement.executeQuery();

            // if there is a match in the db, return true (valid user)
            if(resultSet.next()){
                return true;
            }

        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        // if there is no match, return false (not a valid user)
        return false;
    }
}
