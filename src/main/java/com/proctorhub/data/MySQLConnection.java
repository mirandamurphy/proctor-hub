package com.proctorhub.data;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.enterprise.inject.Vetoed;
import java.sql.Connection;
import java.sql.SQLException;

/**
 * Connects to MySQL database and creates a connection pool of size 20
 * @author Miranda
 *
 */

@Vetoed
public class MySQLConnection implements ConnectionPool {

    private static final String USERNAME = "ph_user";
    private static final String PASSWORD = "CST8288";
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/proctor_hub";
    private static final int MAX_POOL_SIZE = 20;
    private volatile static MySQLConnection INSTANCE;
    private final HikariDataSource dataSource;

    private MySQLConnection(){
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(JDBC_URL);
        config.setUsername(USERNAME);
        config.setPassword(PASSWORD);
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setMaximumPoolSize(MAX_POOL_SIZE);
        this.dataSource = new HikariDataSource(config);
    }

    public static MySQLConnection getInstance(){
        if (INSTANCE == null){
            synchronized (MySQLConnection.class){
                if(INSTANCE == null){
                    INSTANCE = new MySQLConnection();
                }
            }
        }
        return INSTANCE;
    }

    @Override
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }


}
