package com.proctorhub.dao;

import com.proctorhub.data.ConnectionPool;
import com.proctorhub.model.User;
import com.proctorhub.data.MySQLConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.enterprise.context.Dependent;
import java.sql.*;


@Dependent
public class MySQLUserRepository implements UserRepository {

    private final ConnectionPool connectionPool;
    private static final Logger LOGGER = LoggerFactory.getLogger(MySQLUserRepository.class);



    private static final String INSERT_USER = "INSERT INTO user(email, password_hash, role_id, institution_id,  first_name, last_name) values (?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_USER_VERIFICATION_STATUS = "UPDATE user SET verified_status = true WHERE institution_id = ?";
    private static final String SELECT_EMAIL_EXISTS = "SELECT EXISTS(SELECT 1 FROM user WHERE email = ?)";
    private static final String SELECT_USER_BY_EMAIL = "SELECT email, password_hash, verified_status, role_id, institution_id, first_name, last_name FROM user WHERE email = ? ";

    public MySQLUserRepository(ConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }


    @Override
    public boolean saveUser(User user) {
        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(INSERT_USER)) {

            stmt.setString(1, user.getEmail());
            stmt.setString(2, user.getPasswordHash());
            stmt.setInt(3, user.getRoleId());
            stmt.setString(4, user.getInstId());
            stmt.setString(5, user.getFirstName());
            stmt.setString(6, user.getLastName());

            LOGGER.info("Inserting user with instId={} and roleId={}", user.getInstId(), user.getRoleId());

            int rowCount = stmt.executeUpdate();
            return rowCount > 0; // return true if insert was successful

        } catch (SQLException e) {
            LOGGER.error("SQL Exception while inserting user ", e);
        }
        return false;
    }

    @Override
    public boolean emailExists(String email) {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_EMAIL_EXISTS)) {

            stmt.setString(1, email);
            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1); // returns true if email exists in table
                }
            }
        } catch (SQLException e) {
            LOGGER.error("SQL Exception while checking if email: {} exists ", email, e);
        }
        return false;
    }

    @Override
    public User findByEmail(String email) {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_USER_BY_EMAIL)) {

            stmt.setString(1, email);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User.UserBuilder()
                            .email(rs.getString("email"))
                            .passwordHash(rs.getString("password_hash"))
                            .verifiedStatus(rs.getBoolean("verified_status"))
                            .roleId(rs.getInt("role_id"))
                            .instId(rs.getString("institution_id"))
                            .firstName(rs.getString("first_name"))
                            .lastName(rs.getString("last_name"))
                            .build();
                }
            }
        } catch (SQLException e){
            LOGGER.error("SQL Exception while getting user by email: {} ", email,  e);
        }
        return null;
    }

    @Override
    public void markVerified(String instId) {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(UPDATE_USER_VERIFICATION_STATUS)) {

            stmt.setString(1, instId);
            stmt.executeUpdate();

        } catch (SQLException e) {
           LOGGER.error("SQL Exception while updating user verification status by inst id : {} ", instId, e);
        }
    }

}





