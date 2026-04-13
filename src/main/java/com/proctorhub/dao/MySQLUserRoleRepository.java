package com.proctorhub.dao;
import com.proctorhub.data.ConnectionPool;
import com.proctorhub.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Data Access Object for managing {@link User} entities using a JDBC Driver and MySQL database.
 * Provides CRUD operations and custom search methods for user-related data in persistent storage.
 */
@Dependent
public class MySQLUserRoleRepository implements UserRoleRepository {

    private final ConnectionPool connectionPool;
    private static final Logger LOGGER = LoggerFactory.getLogger(MySQLUserRoleRepository.class);

    private static final String SELECT_INST_ID_EXISTS = "SELECT EXISTS(SELECT 1 FROM user_role WHERE institution_id = ?)";
    private static final String SELECT_ROLE_ID_BY_INSTITUTION_ID = "SELECT role_id FROM user_role WHERE institution_id = ?";

    @Inject
    public MySQLUserRoleRepository(ConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    /**
     * Checks if an institution ID exists in the user_role table.
     *
     * @param instId the institution ID to check
     * @return true if the ID exists, false otherwise
     */
    @Override
    public boolean instIdExists(String instId) {
        try (Connection connection = connectionPool.getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_INST_ID_EXISTS)) {

            stmt.setString(1, instId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1); // return true if instId exists
                }
            }
        } catch (SQLException e) {
            LOGGER.error("SQL Exception while checking if instId: {} exists ", instId, e);
        }
        return false;
    }

    /**
     * Retrieves the role ID associated with an institution ID.
     *
     * @param instId the institution ID
     * @return the role ID, or -1 if not found
     */
    @Override
    public int findRoleId(String instId){

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement stmt = connection.prepareStatement(SELECT_ROLE_ID_BY_INSTITUTION_ID)) {

            stmt.setString(1, instId);
            try(ResultSet rs = stmt.executeQuery()) {
                if(rs.next()){
                    return rs.getInt("role_id");
                }
            }
        } catch (SQLException e) {
            LOGGER.error("SQL Exception while getting role by inst id {} ", instId,  e);
        }
        return -1; // if no id found
    }

}


