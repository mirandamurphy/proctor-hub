package com.proctorhub.dao;

import com.proctorhub.beans.UserRole;
import com.proctorhub.exceptions.DataAccessException;
import com.proctorhub.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import static java.nio.file.Files.exists;

/**
 * Allows access to the user_role MySQL table
 *
 * @author Miranda
 *
 */
public class UserRoleDao {

    /**
     * Method to determine if the user entered institutionId at registration is in the database
     *
     * @param institutionId institutionId user entered at registration
     * @return true if valid institutionId was entered
     */

    public boolean isValidInstitutionId(String institutionId) throws DataAccessException {
        final String VALIDATE_INST_ID_QUERY = "SELECT 1 FROM user_role WHERE institution_id = ?";
//        final String VALIDATE_INST_ID_QUERY = "SELECT COUNT(*) FROM user_role WHERE INSTITUTION_ID = ?";
        try (Connection connection = DBConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(VALIDATE_INST_ID_QUERY)) {

            statement.setString(1, institutionId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.isBeforeFirst()) {
                    System.out.println("Result set is empty");
                    return true;
                }
            }
        } catch (ClassNotFoundException | SQLException exception) {
            //throw new DataAccessException("Error validating institution ID" z, exception);
            exception.printStackTrace();
        }
        return false;
    }


    /**
     * Method to get institution assigned user role based on institution id
     *
     * @param institutionId institutionId user entered at registration
     * @return user role
     */
    public Optional<UserRole> getRoleByInstitutionId(String institutionId) throws DataAccessException {
        final String ASSIGN_ROLE_QUERY = "SELECT ROLE_ID, institution_id, role_name FROM user_role WHERE INSTITUTION_ID = ?";
        try (Connection connection = DBConnection.getConnectionToDatabase();
             PreparedStatement statement = connection.prepareStatement(ASSIGN_ROLE_QUERY)) {

            statement.setString(1, institutionId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {

                    return Optional.of(
                            new UserRole(
                                    resultSet.getString("institution_id"),
                                    resultSet.getInt("role_id"),
                                    resultSet.getString("role_name")
                            )
                    );
                } return Optional.empty();
            }
        } catch (ClassNotFoundException | SQLException exception) {
            throw new DataAccessException("Error retrieving role based on institution ID", exception);
        }
    }
}


