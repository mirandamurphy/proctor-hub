package com.proctorhub.dao;
import com.proctorhub.data.MySQLConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @author Miranda
 */
public class UserRoleDao {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserRoleDao.class);

    private static final String SELECT_INST_ID_EXISTS = "SELECT EXISTS(SELECT 1 FROM user_role WHERE institution_id = ?)";
    private static final String SELECT_ROLE_ID_BY_INSTITUTION_ID = "SELECT role_id FROM user_role WHERE institution_id = ?";

    public boolean doesInstIdExist(String instId) {
        try (Connection connection = MySQLConnection.getInstance().getConnection();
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

    public int getRoleByInstId(String instId){

        try (Connection connection = MySQLConnection.getInstance().getConnection();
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


