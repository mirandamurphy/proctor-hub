package com.proctorhub.data;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;

@ApplicationScoped
public class ConnectionPoolProducer {

    @Produces
    @ApplicationScoped
    public ConnectionPool connectionPool() {
        return MySQLConnection.getInstance();
    }
}
