package com.proctorhub.dao;

import com.proctorhub.beans.UserRole;
import com.proctorhub.util.DBConnection;

import java.sql.*;

/**
 * @author Miranda
 *
 * This will allow for retrieval of role based on institution id pattern upon registration
 */
public class UserRoleDao {

    public static void addRoleToUser(UserRole userRole) {

        try {
            Connection connection = DBConnection.getConnectionToDatabase();

            final String ASSIGN_ROLE_QUERY = "SELECT ROLE_ID FROM user_role WHERE INSTITUTION_ID = ?";

            PreparedStatement statement = connection.prepareStatement(ASSIGN_ROLE_QUERY);
            statement.setString(1, userRole.getInstitutionId());

            ResultSet resultSet = statement.executeQuery();

            if(resultSet.next()){

               int roleId = resultSet.getInt("role_id");
               String roleName = resultSet.getString("role_name");


                // get role_id and attach role to user (which will executed at registration)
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
