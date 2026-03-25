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

    // called during reg, checks if instId exists
    private static final String DOES_INST_ID_EXIST = "SELECT EXISTS(SELECT 1 FROM user_role WHERE institution_id = ?)";
    private static final String GET_ROLE_ID_BY_INST_ID = "SELECT role_id FROM user_role WHERE institution_id = ?";


    //determine if the user entered institutionId at registration is in the database
    public boolean doesInstIdExist(String instId) {
        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(DOES_INST_ID_EXIST)) {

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

    // take user entered instId at reg and find role assigned in database
    public int getRoleByInstId(String instId){

        try (Connection connection = MySQLConnection.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(GET_ROLE_ID_BY_INST_ID)) {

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


