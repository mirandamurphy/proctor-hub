package com.proctorhub.dao;

import com.proctorhub.model.User;
import com.proctorhub.model.UserRole;
import com.proctorhub.data.MySQLConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * UserDao runs SQL, returns data, and maps database to objects
 * @author Miranda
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
    // TODO: DELEGATE VALIDATION
    private static final String DOES_EMAIL_EXIST = "SELECT EXISTS(SELECT 1 FROM user WHERE email = ?)";
    private static final String UPDATE_VERIFICATION_STATUS = "UPDATE user SET verified_status = true WHERE EMAIL = ?";

    // TODO: potentially merge this with GET_EMAILS_BY_INST_ID
    private static final String GET_USER_BY_EMAIL = "SELECT email, password_hash , verified_status FROM user WHERE email = ? ";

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
            LOG.error("SQL Exception while inserting user ", e);
        }
    }

  // called at registration and checks if email already exists in the database
    public boolean doesEmailExist(String email) throws SQLException {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(DOES_EMAIL_EXIST)) {

            stmt.setString(1, email);
            try(ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1); // returns true if email exists in table
                }
            }
        } catch (SQLException e) {
            LOG.error("SQL Exception while checking if email exists ", e);
        }
        return false;
    }


    // TODO: Remove validation logic, delegate out
    // This method updates the verification status of a user account
    public boolean verifyUserAccount(String email) throws SQLException {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(UPDATE_VERIFICATION_STATUS)) {

            stmt.setString(1, email);

            int rowCount = stmt.executeUpdate();

            return rowCount > 0;

        } catch (SQLException e) {
           LOG.error("SQL Exception, Error updating user verified status", e);
        }
        return false;
    }

    public User getUserByEmail(String email) throws SQLException {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(GET_USER_BY_EMAIL)) {
            stmt.setString(1, email);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                            rs.getString("email"),
                            rs.getString("password_hash"),
                            rs.getBoolean("verified_status")
                    );
                }
            }
        } catch (SQLException e){
            LOG.error("SQL Exception, error getting user by email", e);
        }
        return null;
    }

    private static void logConnectionSuccessful() {
        LOG.info("Connection successfully acquired from the pool!");
    }

}





