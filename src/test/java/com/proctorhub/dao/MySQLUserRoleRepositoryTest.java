package com.proctorhub.dao;

import com.proctorhub.data.ConnectionPool;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MySQLUserRoleRepositoryTest {

    @Mock
    private ConnectionPool connectionPool;

    @Mock
    private Connection connection;

    @Mock
    private PreparedStatement stmt;

    @Mock
    private ResultSet rs;

    private MySQLUserRoleRepository repository;

    @BeforeEach
    void setUp() throws Exception {
        repository = new MySQLUserRoleRepository(connectionPool);
        when(connectionPool.getConnection()).thenReturn(connection);
    }

    @Test
    void instIdExists_whenInstIdExists_shouldReturnTrue() throws Exception {
        String SELECT_INST_ID_EXISTS = "SELECT EXISTS(SELECT 1 FROM user_role WHERE institution_id = ?)";

        when (connection.prepareStatement(SELECT_INST_ID_EXISTS)).thenReturn(stmt);
        when(stmt.executeQuery()).thenReturn(rs);
        when(rs.next()).thenReturn(true);
        when(rs.getBoolean(1)).thenReturn(true);

        boolean result = repository.instIdExists("4031794");

        assertTrue(result);

        verify(stmt).setString(1, "4031794");
    }

    @Test
    void instIdExists_whenInstitutionDoesNotExist_shouldReturnFalse() throws Exception {
        String SELECT_INST_ID_EXISTS = "SELECT EXISTS(SELECT 1 FROM user_role WHERE institution_id = ?)";

        when(connection.prepareStatement(SELECT_INST_ID_EXISTS)).thenReturn(stmt);
        when(stmt.executeQuery()).thenReturn(rs);

        when(rs.next()).thenReturn(false);

        boolean result = repository.instIdExists("999999");

        assertFalse(result);
    }

    @Test
    void findRoleId_whenInstitutionExists_shouldReturnRoleId() throws Exception {
        String SELECT_ROLE_ID_BY_INSTITUTION_ID = "SELECT role_id FROM user_role WHERE institution_id = ?";

        when(connection.prepareStatement(SELECT_ROLE_ID_BY_INSTITUTION_ID)).thenReturn(stmt);
        when(stmt.executeQuery()).thenReturn(rs);

        when(rs.next()).thenReturn(true);
        when(rs.getInt("role_id")).thenReturn(4);

        int result = repository.findRoleId("4031794");

        assertEquals(4, result);

        verify(stmt).setString(1, "4031794");
    }

    @Test
    void findRoleId_whenInstitutionNotFound_shouldReturnMinusOne() throws Exception {
        String SELECT_ROLE_ID_BY_INSTITUTION_ID = "SELECT role_id FROM user_role WHERE institution_id = ?";

        when(connection.prepareStatement(SELECT_ROLE_ID_BY_INSTITUTION_ID)).thenReturn(stmt);
        when(stmt.executeQuery()).thenReturn(rs);

        when(rs.next()).thenReturn(false);

        int result = repository.findRoleId("999999");

        assertEquals(-1, result);
    }





}