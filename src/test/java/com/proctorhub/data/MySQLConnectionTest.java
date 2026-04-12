package com.proctorhub.data;

import com.zaxxer.hikari.HikariDataSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MySQLConnectionTest {


    @BeforeEach
    void resetSingleton() throws Exception {
        Field instance = MySQLConnection.class.getDeclaredField("INSTANCE");
        instance.setAccessible(true);
        instance.set(null, null);
    }

    @Test
    void getInstance_shouldReturnSameInstanceWhenCalledTwice() {
        try (MockedConstruction<HikariDataSource> ignored =
                     mockConstruction(HikariDataSource.class)) {
            MySQLConnection a = MySQLConnection.getInstance();
            MySQLConnection b = MySQLConnection.getInstance();

            assertSame(a, b);
        }
    }

    @Test
    void getInstance_shouldReturnNotNullInstance() {
        try (MockedConstruction<HikariDataSource> ignored =
                     mockConstruction(HikariDataSource.class)) {

            assertNotNull(MySQLConnection.getInstance());
        }
    }

    @Test
    void getConnection_shouldReturnConnectionFromDataSource() throws Exception {
        Connection mockConn = mock(Connection.class);

        try (MockedConstruction<HikariDataSource> ignored =
                     mockConstruction(HikariDataSource.class,
                             (ds, ctx) -> when(ds.getConnection()).thenReturn(mockConn))) {

            Connection result = MySQLConnection.getInstance().getConnection();

            assertSame(mockConn, result);
        }
    }

    @Test
    void getConnection_shouldThrowSQLExceptionWhenDataSourceFails(){
        try (MockedConstruction<HikariDataSource> ignored =
                     mockConstruction(HikariDataSource.class,
                             (ds, ctx) -> when(ds.getConnection())
                                     .thenThrow(new SQLException("DB down")))) {

            assertThrows(SQLException.class,
                    () -> MySQLConnection.getInstance().getConnection());
        }
    }

    @Test
    void getInstance_getInstance_shouldReturnSameInstanceUnderConcurrentAccess() throws Exception {
        try (MockedConstruction<HikariDataSource> ignored =
                     mockConstruction(HikariDataSource.class)) {

            MySQLConnection[] results = new MySQLConnection[2];

            Thread t1 = new Thread(() -> results[0] = MySQLConnection.getInstance());
            Thread t2 = new Thread(() -> results[1] = MySQLConnection.getInstance());

            t1.start();
            t2.start();
            t1.join();
            t2.join();

            assertSame(results[0], results[1]);
        }
    }
}
