package com.proctorhub.data;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Abstraction for obtaining database connections.
 */
public interface ConnectionPool {

    Connection getConnection() throws SQLException;
}
