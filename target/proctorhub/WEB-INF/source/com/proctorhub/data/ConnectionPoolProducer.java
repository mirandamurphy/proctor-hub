package com.proctorhub.data;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.inject.Produces;

/**
 * CDI producer for creating and exposing a {@link ConnectionPool} instance.
 */
@ApplicationScoped
public class ConnectionPoolProducer {

    /**
     * Produces a CDI-managed {@link ConnectionPool} instance.
     *
     * @return the application-scoped connection pool
     */
    @Produces
    @ApplicationScoped
    public ConnectionPool connectionPool() {
        return MySQLConnection.getInstance();
    }
}
