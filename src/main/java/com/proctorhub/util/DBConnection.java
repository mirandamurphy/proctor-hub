package com.proctorhub.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author Miranda
 * Connection to MySQL DB
 */
public class DBConnection {

    // TODO: remove hardcoding of password
    private static final String dbUser = "ph_user";
    private static final String dbPassword = "CST8288";
    private static final String url = "jdbc:mysql://localhost::3306/proctor_hub";

    public static Connection getConnectionToDatabase() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection = DriverManager.getConnection(url, dbUser, dbPassword);
        return connection;
    }
}
