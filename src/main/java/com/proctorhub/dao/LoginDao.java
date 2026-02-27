package com.proctorhub.dao;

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
    private static final String LOGIN_QUERY = "SELECT * FROM USER WHERE email = ? AND password = ?";
    private static final String ADD_REG_QUERY = "INSERT INTO USER("


    public boolean validateCredentials(String username, String enteredPswd){


        // Get connection to db, execute login SQL query,
        //TODO: fix exceptions
        try{
            Connection connection = DBConnection.getConnectionToDatabase();
            PreparedStatement statement = connection.prepareStatement(LOGIN_QUERY);



            // it does not match
            // set parameters in SQL query to what user entered
            statement.setString(1, username);
            statement.setString(2, enteredPswd);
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
