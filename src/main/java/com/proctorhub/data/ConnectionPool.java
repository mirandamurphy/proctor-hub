package com.proctorhub.data;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * @author Miranda
 */
public interface ConnectionPool {
    Connection getConnection() throws SQLException;
    void shutdownDataSource();
}
