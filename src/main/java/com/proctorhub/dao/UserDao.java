package com.proctorhub.dao;

import com.proctorhub.beans.User;
import com.proctorhub.beans.UserRole;
import com.proctorhub.data.MySQLConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @author Miranda
 * TODO: Read all Users, Read 1 user
 */

public class UserDao {
    private static final Logger LOG = LoggerFactory.getLogger(UserDao.class);

    private static final String GET_EMAILS_BY_INST_ID = "SELECT email, institution_id from user WHERE institution_id = ?";
    private static final String FILTER_USERS_BY_ROLE = "SELECT user.email, user.first_name, user.last_name, user.institution_id FROM user " +
            "JOIN user_role ON user.institution_id = user_role.institution_id " +
            "JOIN proctor_hub.role on user.role_id = role.role_id " +
            "WHERE role.role_name = ? " +
            "ORDER BY user.last_name DESC";
    private static final String GET_USER_BY_INST_ID = "SELECT * FROM user WHERE institution_id = ?";
    private static final String CREATE_NEW_USER = "INSERT INTO USER(email, password_hash, role_id, institution_id) values (?, ?, ?, ?)";

    // displays filtered list of users by role
    public List<User> getUsersByRole(String roleName) throws SQLException {
        List<User> users = new ArrayList<>();

        try(Connection connection = MySQLConnection.getInstance().getConnection();
            PreparedStatement stmt = connection.prepareStatement(FILTER_USERS_BY_ROLE)) {

            logConnectionSuccessful();

            stmt.setString(1, roleName);

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                UserRole userRole = new UserRole();
                userRole.setInstId(rs.getString("institution_id"));

                User user = new User();
                user.setUserRole(userRole);
                user.setEmail(rs.getString("email"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));
                users.add(user);
            }
            LOG.info("Users list: {}", users);
        } catch (SQLException e) {
            LOG.error("SQL exception: ", e);
        }
        return users;
    }

    // used to retrieve instId and email for quick lookup
    public Map<String, String> getEmailsByInstId(String instId){
        Map<String, String> instIdToEmailMap = new HashMap<>();

        try(Connection connection = MySQLConnection.getInstance().getConnection();
            PreparedStatement stmt = connection.prepareStatement(GET_EMAILS_BY_INST_ID)) {

            logConnectionSuccessful();

            LOG.info("Query {} successfully prepared!", GET_EMAILS_BY_INST_ID);

            stmt.setString(1, instId);

            LOG.info("Prepared statement string set to: {}", instId);

            ResultSet rs = stmt.executeQuery();

            LOG.info("Query executed");

            while(rs.next()){
                instIdToEmailMap.put(
                        rs.getString("institution_id"), // key
                        rs.getString("email") // value
                );

                LOG.info("Added entry -> InstId: {} Email: {}",
                        rs.getString("institution_id"),
                        rs.getString("email"));
            }

        } catch (SQLException e) {
            LOG.error("SQL exception: ", e);
        }
        return instIdToEmailMap;
    }
    /**
     * This method creates a new user record
     *
     * @param user
     * @throws
     */
    public void createUser(User user) {
        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(CREATE_NEW_USER)) {

            stmt.setString(1, user.getEmail());
            stmt.setString(2, user.getPassword());
            stmt.setInt(3, user.getRole().getRoleId());
            stmt.setString(4, user.getUserRole().getInstId());
            
            int rowCount = stmt.executeUpdate();

            if(rowCount > 0){
                LOG.info("User record successfully inserted!");
            } else {
                LOG.error("No rows were affected, new User record not inserted successfully");
            }
        } catch (SQLException e) {
            LOG.error("Error creating user: ", e);
        }
    }

    /**
     * This method checks if the email entered at registration is already associated with another account
     *
     * @param email
     * @return
     * @throws DataAccessException
     */

    public boolean doesEmailExist(String email) throws DataAccessException {
        final String VALIDATE_EMAIL_QUERY = "SELECT COUNT(*) FROM user WHERE email = ?";
        try (Connection connection = MySQLConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(VALIDATE_EMAIL_QUERY)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                   return resultSet.getInt(1) > 0;
                }
            }
            return false;
        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataAccessException("Error accessing email column in user table", exception);
        }
    }

    /**
     * This method updates the verification status of a user account
     *
     * @param email
     * @return
     * @throws DataInsertException
     */

    public boolean verifyUserAccount(String email) throws DataInsertException {
        final String VERIFY_USER_QUERY = "UPDATE user SET verified_status = 1 WHERE EMAIL = ?";
        try (Connection connection = MySQLConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(VERIFY_USER_QUERY)) {

            statement.setString(1, email);

            int rowsAffected = statement.executeUpdate();
            return rowsAffected > 0;

        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataInsertException("Error updating user verified status", exception);
        }
    }

    public User getUserByEmail(String email) throws DataAccessException {
        final String GET_USER_QUERY = "SELECT email, password , verified_status FROM user WHERE email = ? ";
        try (Connection connection = MySQLConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(GET_USER_QUERY)) {
            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    User user = new User(
                            resultSet.getString("email"),
                            resultSet.getString("password"),
                            resultSet.getInt("verified_status")
                    );
                    return user;
                }
            }
        } catch (ClassNotFoundException | SQLException exception){
            throw new DataAccessException("Error getting user by email", exception);
        }
        return null;
    }

    private static void logConnectionSuccessful() {
        LOG.info("Connection successfully acquired from the pool!");
    }

}





