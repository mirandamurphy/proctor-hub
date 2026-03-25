package com.proctorhub.service;

import com.proctorhub.BCrypt.BCrypt;
import com.proctorhub.model.User;
import com.proctorhub.model.UserRole;
import com.proctorhub.dao.UserDao;
import com.proctorhub.dao.UserRoleDao;
import com.proctorhub.util.AuthService;
import com.proctorhub.util.ValidationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


/**
 * This class coordinates UserDao and UserRoleDao and holds business logic (validations)
 * @author Miranda
 */

public class UserService implements AuthService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UserDao.class);

    private UserDao userDao;
    private UserRoleDao userRoleDao;

    public UserService(UserDao userDao, UserRoleDao userRoleDao){
        this.userDao = userDao;
        this.userRoleDao = userRoleDao;
    }

    private void validateRegistrationInput(String instId, String email, String firstName, String lastName, String password, String confirmPassword){
        if(!userRoleDao.doesInstIdExist(instId)){
            LOGGER.warn("Registration attempt with invalid inst id");
            throw new IllegalArgumentException("Inst id does not exist");
        }

        if(!ValidationUtils.emailPatternMatches(email)){
            LOGGER.warn("Registration attempt with invalid email format");
            throw new IllegalArgumentException("Invalid email format");
        }

        if(userDao.doesEmailExist(email)){
            LOGGER.warn("Registration attempt with email already registered to an account");
            throw new IllegalArgumentException("Email already registered to an account");
        }

        if(!ValidationUtils.isNameNullOrEmpty(firstName)){
            LOGGER.warn("Registration attempt with empty First Name");
            throw new IllegalArgumentException("First Name is empty");
        }

        if(!ValidationUtils.isNameNullOrEmpty(lastName)){
            LOGGER.warn("Registration attempt with empty Last Name");
            throw new IllegalArgumentException("Last Name is empty");
        }

        if (!ValidationUtils.passwordsMatch(password, confirmPassword)) {
            LOGGER.warn("Registration attempt with passwords that do not match");
            throw new IllegalArgumentException("Passwords do not match");
        }
    }

     public void createNewUser(String instId, String email, String firstName, String lastName, String password){
        User user = new User(email, firstName, lastName, password);
        int roleId = userRoleDao.getRoleByInstId(instId);
        user.setUserRole();
        userDao.insertNewUser(user);
     }

    public void registerUser(String instId, String email, String firstName, String lastName, String password, String confirmPassword){

        validateRegistrationInput(instId, email, password, confirmPassword);

        confirmPassword = null;
        password = BCrypt.hashpw(password, BCrypt.gensalt());


        User user = new User(email, password, instId);


        // assign role based on instId
        Optional<UserRole> userRole = userRoleDao.getRoleForInstitutionId(user.getUserRole());
        user.setUserRole(userRole.orElse(null));
        userDao.createUser(user);

    }

    public User verifyLoginCredentials(String email, String password) throws InvalidCredentialsException {

        if (!userDao.doesEmailExist(email)) {
            throw new InvalidCredentialsException("Invalid email");
        }

        User user = userDao.getUserByEmail(email);

        if (user.getVerifiedStatus()) {
            if (!BCrypt.checkpw(password, user.getPasswordHash())) {
                throw new InvalidCredentialsException("Invalid password");
            }
        }
        return user;
    }

    @Override
    public boolean authLogin(String email, String password) {
        return false;
    }

    @Override
    public boolean authRegistration(String instId, String email, String password, String confirmPassword) throws IllegalArgumentException {
        return false;
    }
}


