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

    private static final Logger LOGGER = LoggerFactory.getLogger(UserDao.class);

    // called during reg, inserts new user into database
    private static final String INSERT_NEW_USER = "INSERT INTO USER(institution_id, email, first_name, last_name,  password_hash, role_id) values (?, ?, ?, ?, ?, ?)";
    // called during reg, checks if email is already associated with an account
    private static final String DOES_EMAIL_EXIST = "SELECT EXISTS(SELECT 1 FROM user WHERE email = ?)";
    //
    private static final String GET_USER_BY_EMAIL = "SELECT email, password_hash , verified_status FROM user WHERE email = ? ";
    // called during login, checks if credentials user entered are in the database
    private static final String GET_USER_BY_LOGIN_CRED = "SELECT * FROM user WHERE email = ? AND password_hash = ?";
    // get password hash by email entered at login
    private static final String GET_PSWD_HASH_BY_EMAIL = "SELECT password_hash FROM user WHERE email = ?";
    // filters users by role, to display list in JSP pages
    private static final String FILTER_USERS_BY_ROLE = "SELECT user.email, user.first_name, user.last_name, user.institution_id FROM user " +
            "JOIN user_role ON user.institution_id = user_role.institution_id " +
            "JOIN proctor_hub.role on user.role_id = role.role_id " +
            "WHERE role.role_name = ? " +
            "ORDER BY user.last_name DESC";
    private static final String GET_EMAILS_BY_INST_ID = "SELECT email, institution_id from user WHERE institution_id = ?";
    // called during account verification, updated status to verified
    private static final String UPDATE_VERIFICATION_STATUS = "UPDATE user SET verified_status = true WHERE institution_id = ?";
    private static final String UPDATE_USER_PSWD = "UPDATE user SET password_hash = ? WHERE institution_id = ?";
    private static final String DELETE_USER_BY_INST_ID = "DELETE FROM user WHERE institution_id = ?";


    private static final String GET_USER_BY_INST_ID = "SELECT * FROM user WHERE institution_id = ?";


    // inserts a new user
    public boolean insertNewUser(User user) {
        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(INSERT_NEW_USER)) {

            stmt.setString(1, user.getInstId());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getFirstName());
            stmt.setString(4, user.getLastName());
            stmt.setString(5, user.getPasswordHash());
            stmt.setInt(6, user.getRoleId());

            int rowCount = stmt.executeUpdate();
            return rowCount > 0; // return true if insert was successful

        } catch (SQLException e) {
            LOGGER.error("SQL Exception while inserting user ", e);
        }
        return false;
    }


    // called at registration and checks if email already exists in the database
    public boolean doesEmailExist(String email) {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(DOES_EMAIL_EXIST)) {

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
             PreparedStatement stmt = connection.prepareStatement(GET_USER_BY_EMAIL)) {

            logConnectionSuccessful();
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
            LOGGER.error("SQL Exception while getting user by email: {} ", email,  e);
        }
        return null;
    }



    // called during login, checks if credentials user entered are in the database
    public boolean doLoginCredentialsExist(String email, String password){
        try(Connection connection = MySQLConnection.getInstance().getConnection();
            PreparedStatement stmt = connection.prepareStatement(GET_USER_BY_LOGIN_CRED)){
            logConnectionSuccessful();

            stmt.setString(1, email);
            stmt.setString(2, password);

            try(ResultSet rs = stmt.executeQuery()){
                if (rs.next()) {
                    return rs.getBoolean(1); // returns true if login credentials exist in table
                }
            }
        } catch (SQLException e) {
            LOGGER.error("SQL exception while checking if login credentials exist for email: {} ", email,  e);
        }
        return false;
    }

    // displays filtered list of users by role
    public List<User> getUsersByRole(String roleName){
        List<User> users = new ArrayList<>();
        try(Connection connection = MySQLConnection.getInstance().getConnection();
            PreparedStatement stmt = connection.prepareStatement(FILTER_USERS_BY_ROLE)) {

            logConnectionSuccessful();
            stmt.setString(1, roleName);

            try(ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {

                    User user = new User();
                    user.setInstId(rs.getString("institution_id"));
                    user.setEmail(rs.getString("email"));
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

    // used to retrieve instId and email for quick lookup
    public Map<String, String> getEmailsByInstId(String instId){
        Map<String, String> instIdToEmailMap = new HashMap<>();

        try(Connection connection = MySQLConnection.getInstance().getConnection();
            PreparedStatement stmt = connection.prepareStatement(GET_EMAILS_BY_INST_ID)) {

            logConnectionSuccessful();
            stmt.setString(1, instId);
            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                instIdToEmailMap.put(
                        rs.getString("institution_id"), // key
                        rs.getString("email") // value
                );

                LOGGER.info("Added entry -> InstId: {} Email: {}",
                        rs.getString("institution_id"),
                        rs.getString("email"));
            }

        } catch (SQLException e) {
            LOGGER.error("SQL exception while getting emails by instId: {} ", instId,  e);
        }
        return instIdToEmailMap;
    }

    // This method updates the verification status of a user account
    public boolean updateVerificationStatus(String instId) {

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(UPDATE_VERIFICATION_STATUS)) {

            logConnectionSuccessful();
            stmt.setString(1, instId);
            int rowCount = stmt.executeUpdate();
            return rowCount > 0; // return true if update was successful

        } catch (SQLException e) {
           LOGGER.error("SQL Exception while updating user verification status by inst id : {} ", instId, e);
        }
        return false;
    }

    public void updateUserPswd(String newPassword, String instId){
        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(UPDATE_USER_PSWD)){

                 stmt.setString(1, newPassword);
                 stmt.setString(2, instId);
                 stmt.execute();
        } catch (SQLException e) {
            LOGGER.error("SQL Exception while updating user password ", e);
        }
    }

    public void deleteUserByInstId(String instId){
        try(Connection connection = MySQLConnection.getInstance().getConnection();
        PreparedStatement stmt = connection.prepareStatement(DELETE_USER_BY_INST_ID)) {
            logConnectionSuccessful();

            stmt.setString(1, instId);
            stmt.execute();

        } catch (SQLException e) {
            LOGGER.error("SQL exception while deleting user by inst id: {} ", instId, e);
        }
    }

    private static void logConnectionSuccessful() {
        LOGGER.info("Connection successfully acquired from the pool!");
    }

}





