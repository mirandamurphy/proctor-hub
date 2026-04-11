package com.proctorhub.dao;

import com.proctorhub.model.User;
import com.proctorhub.data.MySQLConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 * UserDao runs SQL, returns data, and maps database to objects
 * @author Miranda
 */

public class UserDao {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserDao.class);

    // MODIFY QUERIES
    private static final String INSERT_USER = "INSERT INTO user(email, password_hash, role_id, institution_id,  first_name, last_name) values (?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_USER_VERIFICATION_STATUS = "UPDATE user SET verified_status = true WHERE institution_id = ?";
    private static final String UPDATE_USER_PASSWORD = "UPDATE user SET password_hash = ? WHERE institution_id = ?";
    private static final String DELETE_USER_BY_INST_ID = "DELETE FROM user WHERE institution_id = ?";

    // READ QUERIES
    private static final String SELECT_EMAIL_EXISTS = "SELECT EXISTS(SELECT 1 FROM user WHERE email = ?)";
    private static final String SELECT_USER_BY_EMAIL = "SELECT email, password_hash, verified_status, role_id, institution_id, first_name, last_name FROM user WHERE email = ? ";
    private static final String SELECT_USERS_BY_ROLE = "SELECT user.email, user.institution_id, user.first_name, user.last_name FROM user " +
            "JOIN user_role ON user.institution_id = user_role.institution_id " +
            "JOIN proctor_hub.role on user.role_id = role.role_id " +
            "WHERE role.role_name = ? " +
            "ORDER BY user.last_name DESC";

    public boolean insertNewUser(User user) {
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

    public boolean doesEmailExist(String email) {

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

    public User getUserByEmail(String email) {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_USER_BY_EMAIL)) {

            stmt.setString(1, email);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setEmail(rs.getString("email"));
                    user.setPasswordHash(rs.getString("password_hash"));
                    user.setVerifiedStatus(rs.getBoolean("verified_status"));
                    user.setRoleId(rs.getInt("role_id"));
                    user.setInstId(rs.getString("institution_id"));
                    user.setFirstName(rs.getString("first_name"));
                    user.setLastName(rs.getString("last_name"));
                    return user;
                }
            }
        } catch (SQLException e){
            LOGGER.error("SQL Exception while getting user by email: {} ", email,  e);
        }
        return null;
    }


    // displays filtered list of users by role, can be used in dashboard for accommodation or exam management
    public List<User> getUsersByRole(String roleName){
        List<User> users = new ArrayList<>();
        try(Connection connection = MySQLConnection.getInstance().getConnection();
            PreparedStatement stmt = connection.prepareStatement(SELECT_USERS_BY_ROLE)) {

            stmt.setString(1, roleName);

            try(ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {

                    User user = new User();
                    user.setEmail(rs.getString("email"));
                    user.setInstId(rs.getString("institution_id"));
                    user.setFirstName(rs.getString("first_name"));
                    user.setLastName(rs.getString("last_name"));
                    users.add(user);
                }
                LOGGER.info("Users list: {}", users);
            }
        } catch (SQLException e) {
            LOGGER.error("SQL exception while filtering users by role name {}, exception:  ", roleName,  e);
        }
        return users;
    }

    public void updateVerificationStatus(String instId) {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(UPDATE_USER_VERIFICATION_STATUS)) {

            stmt.setString(1, instId);
            stmt.executeUpdate();

        } catch (SQLException e) {
           LOGGER.error("SQL Exception while updating user verification status by inst id : {} ", instId, e);
        }
    }

    // used for resetting user password
    public void updateUserPswd(String newPassword, String instId){
        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(UPDATE_USER_PASSWORD)){

                 stmt.setString(1, newPassword);
                 stmt.setString(2, instId);
                 stmt.execute();
        } catch (SQLException e) {
            LOGGER.error("SQL Exception while updating user password ", e);
        }
    }

    // can be used by admin to delete user
    public void deleteUserByInstId(String instId){
        try(Connection connection = MySQLConnection.getInstance().getConnection();
        PreparedStatement stmt = connection.prepareStatement(DELETE_USER_BY_INST_ID)) {

            stmt.setString(1, instId);
            stmt.execute();

        } catch (SQLException e) {
            LOGGER.error("SQL exception while deleting user by inst id: {} ", instId, e);
        }
    }


}





