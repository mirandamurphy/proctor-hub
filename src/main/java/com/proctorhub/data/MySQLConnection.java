package com.proctorhub.data;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * @author Miranda
 * Connects to MySQL database and creates a connection pool of size 10
 */
public class MySQLConnection implements ConnectionPool {

    //TODO: Move credentials to property file or environment variables (need to look into)
    private static final String UNAME = "ph_user";
    private static final String PASSWORD = "CST8288";
    private static final String URL = "jdbc:mysql://localhost:3306/proctor_hub";
    private volatile static MySQLConnection INSTANCE;
    private final HikariDataSource dataSource;
    private final int MAX_POOL_SIZE = 10;
    private final AtomicBoolean isShutdown = new AtomicBoolean();
    private static final Logger LOG = LoggerFactory.getLogger(MySQLConnection.class);


    // Double-Checked Locking Singleton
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

    // to be called after every query to give connection back to pool
    // do not need if using try-with-resources
    @Override
    public void releaseConnection(Connection connection) {
        try{
            if(connection != null && !connection.isClosed()){
                connection.close();
            }
        } catch (SQLException e) {
            LOG.error("SQL Exception: ", e);
        }
    }

    // to be called to close entire connection pool at end of app
    @Override
    public void shutdownDataSource(){
        if(isShutdown.compareAndSet(false, true)){
            dataSource.close();
        }
    }
}
