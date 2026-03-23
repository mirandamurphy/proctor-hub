package com.proctorhub.data;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.pool.HikariPool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author Miranda
 * Connection to MySQL DB
 */
public class MySQLConnection implements ConnectionPool {

    //TODO: Move credentials to property file or environment variables (need to look into)
    private static final String UNAME = "ph_user";
    private static final String PASSWORD = "CST8288";
    private static final String URL = "jdbc:mysql://localhost:3306/proctor_hub";
    public volatile static MySQLConnection INSTANCE;
    private final HikariDataSource dataSource;
    private final int MAX_POOL_SIZE = 10;
    private final AtomicBoolean isShutdown = new AtomicBoolean();
    private static final Logger LOGGER = LoggerFactory.getLogger(MySQLConnection.class);
    private volatile HikariPool pool;

    /**
     * Creates a new MySQL Connection Pool of 10
     */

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


    private MySQLConnection(){
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(URL);
        config.setUsername(UNAME);
        config.setPassword(PASSWORD);
        config.setDriverClassName("com.mysql.cj.jdbc.Driver");
        config.setMaximumPoolSize(MAX_POOL_SIZE);
        this.dataSource = new HikariDataSource(config);
    }



    @Override
    public Connection getConnection() throws SQLException {
        return dataSource.getConnection();
    }

    @Override
    public void releaseConnection(Connection connection) {
        try{
            if(connection != null && !connection.isClosed()){
                connection.close();
            }
        } catch (SQLException e) {
            LOGGER.error("SQL Exception: ", e);
        }
    }
}
