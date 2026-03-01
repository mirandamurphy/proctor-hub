package com.proctorhub.dao;

import com.proctorhub.beans.Role;
import com.proctorhub.util.DBConnection;

import java.sql.*;

/**
 * @author Miranda
 * <p>
 * This will allow for retrieval of role based on institution id pattern upon registration
 */
public class InstitutionRoleDao {

    public static void addRoleToUser() {

        try {
            Connection connection = DBConnection.getConnectionToDatabase();

            final String ASSIGN_ROLE_QUERY = "SELECT ROLE_ID FROM INSTITUTION_ROLE WHERE INSTITUTION_ID = ?";

            PreparedStatement statement = connection.prepareStatement(ASSIGN_ROLE_QUERY);
            statement.setString(1, role.);
            statement.executeQuery();

            // get exam PK from Exam table
            if (resultSet.next()) {
                exam.setExamId(resultSet.getInt(1));
                resultSet.close();
                statement.close();
            }

        } catch (ClassNotFoundException exception) {
            exception.printStackTrace();
        } catch (SQLException exception) {
            exception.printStackTrace();
        }
    }



    PreparedStatement statement = n

    public RoleDao() throws SQLException, ClassNotFoundException {
    }
}
