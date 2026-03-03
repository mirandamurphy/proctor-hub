package com.proctorhub.dao;

import com.proctorhub.beans.User;
import com.proctorhub.beans.UserRole;
import com.proctorhub.util.DBConnection;

import java.sql.*;

/**
 * @author Miranda
 *
 * This will allow for retrieval of role based on institution id pattern upon registration
 */
public class UserRoleDao {

    public UserRole addRoleToUser(String institutionId) {
        UserRole userRole = null;
        try {
            Connection connection = DBConnection.getConnectionToDatabase();

            final String ASSIGN_ROLE_QUERY = "SELECT ROLE_ID FROM user_role WHERE INSTITUTION_ID = ?";

            PreparedStatement statement = connection.prepareStatement(ASSIGN_ROLE_QUERY);
            statement.setString(1, institutionId);

            ResultSet resultSet = statement.executeQuery();

            // if there is a match
            if (resultSet.next()) {
                userRole = new UserRole();
                userRole.setInstitutionId(resultSet.getString("institution_id"));
                userRole.setRoleId(resultSet.getInt("role_id"));
                userRole.setRoleName(resultSet.getString("role_name"));
            }
        } catch (ClassNotFoundException exception) {
            exception.printStackTrace();
        } catch (SQLException exception) {
            exception.printStackTrace();
        }

        return userRole;
    }
}


