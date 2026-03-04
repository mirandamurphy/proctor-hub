package com.proctorhub.service;

import com.proctorhub.beans.User;
import com.proctorhub.beans.UserRole;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;

import java.util.Optional;

public class UserService {

    private UserDao userDao = new UserDao();
    private UserRoleDao userRoleDao = new UserRoleDao();

    public void registerUser(User user){
        Optional<UserRole> userRole = userRoleDao.getRoleByInstitutionId(user.getInstitutionId());
        user.setUserRole(userRole);
        userDao.createUser(user);

    }
}


