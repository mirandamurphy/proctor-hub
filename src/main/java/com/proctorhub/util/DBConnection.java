package com.proctorhub.util;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author Miranda
 * Connection to MySQL DB
 */
public class DBConnection {

    private static Connection connection = null;
    DataSource dataSource = null;


    private static final String UNAME = "ph_user";
    private static final String DB_PASSWORD = "CST8288";
    private static final String URL = "jdbc:mysql://localhost:3306/proctor_hub";

//    public static Connection getConnectionToDatabase() throws ClassNotFoundException, SQLException {
//        Class.forName("com.mysql.cj.jdbc.Driver");
//        return DriverManager.getConnection(URL, UNAME, DB_PASSWORD);
//    }


    private static DataSource createDataSource() throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        DriverManager.getConnection(URL, UNAME, DB_PASSWORD);
    }


}
