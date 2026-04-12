package com.proctorhub.dao;

import com.proctorhub.data.ConnectionPool;
import com.proctorhub.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;


@ExtendWith(MockitoExtension.class)
class MySQLUserRepositoryTest {

    @Mock
    private ConnectionPool connectionPool;

    @Mock
    private Connection connection;

    @Mock
    private PreparedStatement stmt;

    @Mock
    private ResultSet rs;

    private MySQLUserRepository repository;

    @BeforeEach
    void setUp() throws Exception {
        repository = new MySQLUserRepository(connectionPool);
        when(connectionPool.getConnection()).thenReturn(connection);
    }

    @Test
    void saveUser_validUser_ShouldReturnTrue() throws Exception {
        String INSERT_USER = "INSERT INTO user(email, password_hash, role_id, institution_id,  first_name, last_name) values (?, ?, ?, ?, ?, ?)";

        User user = new User.UserBuilder()
                .email("test@test.com")
                .passwordHash("password")
                .roleId(1)
                .instId("4198501")
                .firstName("Sally")
                .lastName("Smith")
                .build();

        when(connectionPool.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(INSERT_USER)).thenReturn(stmt);
        when(stmt.executeUpdate()).thenReturn(1);

        boolean result = repository.saveUser(user);

        assertTrue(result);

        verify(connection).prepareStatement(INSERT_USER);

        verify(stmt).setString(1, "test@test.com");
        verify(stmt).setString(2, "password");
        verify(stmt).setInt(3, 1);
        verify(stmt).setString(4, "4198501");
        verify(stmt).setString(5, "Sally");
        verify(stmt).setString(6, "Smith");

        verify(stmt).executeUpdate();
    }


    @Test
    void saveUser_whenInsertFails_shouldReturnFalse() throws Exception {
        String INSERT_USER = "INSERT INTO user(email, password_hash, role_id, institution_id,  first_name, last_name) values (?, ?, ?, ?, ?, ?)";

        User user = new User.UserBuilder()
                .email("test@test.com")
                .passwordHash("password")
                .roleId(1)
                .instId("4198503")
                .firstName("Sally")
                .lastName("Smith")
                .build();

        when(connection.prepareStatement(INSERT_USER)).thenReturn(stmt);
        when(stmt.executeUpdate()).thenReturn(0);

        boolean result = repository.saveUser(user);

        assertFalse(result);
    }

    @Test
    void emailExists_whenEmailExists_shouldReturnTrue() throws Exception {
        String SELECT_EMAIL_EXISTS = "SELECT EXISTS(SELECT 1 FROM user WHERE email = ?)";

        when(connection.prepareStatement(SELECT_EMAIL_EXISTS)).thenReturn(stmt);
        when(stmt.executeQuery()).thenReturn(rs);

        when(rs.next()).thenReturn(true);
        when(rs.getBoolean(1)).thenReturn(true);

        boolean result = repository.emailExists("test@test.com");

        assertTrue(result);

        verify(stmt).setString(1, "test@test.com");
    }

    @Test
    void emailExists_whenDoesntExist_shouldReturnFalse() throws Exception {
        String SELECT_EMAIL_EXISTS = "SELECT EXISTS(SELECT 1 FROM user WHERE email = ?)";

        when(connection.prepareStatement(SELECT_EMAIL_EXISTS)).thenReturn(stmt);
        when(stmt.executeQuery()).thenReturn(rs);

        when(rs.next()).thenReturn(false);

        boolean result = repository.emailExists("doesnotexist@test.com");

        assertFalse(result);
    }

    @Test
    void findByEmail_whenUserExists_shouldReturnUser() throws Exception {
        String SELECT_USER_BY_EMAIL = "SELECT email, password_hash, verified_status, role_id, institution_id, first_name, last_name FROM user WHERE email = ? ";

        when(connectionPool.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(SELECT_USER_BY_EMAIL)).thenReturn(stmt);
        when(stmt.executeQuery()).thenReturn(rs);

        when(rs.next()).thenReturn(true);

        when(rs.getString("email")).thenReturn("test@test.com");
        when(rs.getString("password_hash")).thenReturn("password");
        when(rs.getBoolean("verified_status")).thenReturn(true);
        when(rs.getInt("role_id")).thenReturn(1);
        when(rs.getString("institution_id")).thenReturn("4198501");
        when(rs.getString("first_name")).thenReturn("Sally");
        when(rs.getString("last_name")).thenReturn("Smith");

        User user = repository.findByEmail("test@test.com");

        assertNotNull(user);
        assertEquals("Sally", user.getFirstName());
        assertEquals("Smith", user.getLastName());
        assertEquals("4198501", user.getInstId());
    }

    @Test
    void emailExists_whenEmailPresent_shouldReturnTrue() throws Exception {

        String SELECT_EMAIL_EXISTS = "SELECT EXISTS(SELECT 1 FROM user WHERE email = ?)";

        when(connectionPool.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(SELECT_EMAIL_EXISTS)).thenReturn(stmt);
        when(stmt.executeQuery()).thenReturn(rs);

        when(rs.next()).thenReturn(true);
        when(rs.getBoolean(1)).thenReturn(true);

        boolean result = repository.emailExists("test@test.com");

        assertTrue(result);

        verify(stmt).setString(1, "test@test.com");
    }

    @Test
    void markVerified_shouldExecuteUpdate() throws Exception {

        String UPDATE_USER_VERIFICATION_STATUS = "UPDATE user SET verified_status = true WHERE institution_id = ?";

        when(connectionPool.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(UPDATE_USER_VERIFICATION_STATUS)).thenReturn(stmt);

        repository.markVerified("4198501");

        verify(stmt).setString(1, "4198501");
        verify(stmt).executeUpdate();
    }

}

