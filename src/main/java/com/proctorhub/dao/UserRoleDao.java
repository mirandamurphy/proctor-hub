package com.proctorhub.dao;

import com.proctorhub.beans.UserRole;
import com.proctorhub.exceptions.DataAccessException;
import com.proctorhub.util.DBConnection;

import java.sql.*;

/**
 * @author Miranda
 *
 * This will allow for retrieval of role based on institution id pattern upon registration
 */
public class UserRoleDao {

    /**
     * @author Miranda
     * Checks if the institutionId the user entered at registration is already in the database
     * @param institutionId institution assigned id
     * @return true (if there is a match) / false (is there is not a match)
     */



    public boolean isValidInstitutionId(String institutionId) throws DataAccessException {
        String VALIDATE_INST_ID_QUERY = "SELECT COUNT(*) FROM user_role WHERE INSTITUTION_ID = ?";
        try (Connection connection = DBConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(VALIDATE_INST_ID_QUERY);) {

            statement.setString(1, institutionId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataAccessException("Error validating institution ID", exception);
        }
        return false;
    }


    /**
     * @author Miranda
     * This method takes the institutionId the user entered at registration and retrieves the
     * role name and role id that it is associated with in the database so that the user role can
     * automatically be assigned at registration.
     * @param institutionId entered at user registration
     * @return userRole saved in the database
     */
    public UserRole getRoleByInstitutionId(String institutionId) {
        UserRole userRole = null;
        try {
            Connection connection = DBConnection.getConnectionToDatabase();

            final String ASSIGN_ROLE_QUERY = "SELECT ROLE_ID, institution_id, role_name FROM user_role WHERE INSTITUTION_ID = ?";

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


