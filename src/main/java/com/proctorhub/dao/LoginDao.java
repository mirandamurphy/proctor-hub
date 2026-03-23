package com.proctorhub.dao;

import com.proctorhub.data.MySQLConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Miranda
 */
public class LoginDao {

    private static final String LOGIN_QUERY = "SELECT * FROM USER WHERE email = ? AND password = ?";



    public boolean validateCredentials(String username, String enteredPswd){

        try{
            Connection connection = MySQLConnection.getConnectionToDatabase();
            PreparedStatement statement = connection.prepareStatement(LOGIN_QUERY);

            statement.setString(1, username);
            statement.setString(2, enteredPswd);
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
