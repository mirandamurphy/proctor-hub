package com.proctorhub.util;

public interface ConnectionPool {
    DBConnection getConnection();
    boolean releaseConnection(DBConnection connection);
    String getUrl();
    String getUser();
    String getPassword();
}
