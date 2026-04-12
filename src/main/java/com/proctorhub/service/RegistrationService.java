package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;
import com.proctorhub.dao.UserRoleRepository;
import com.proctorhub.model.User;
import com.proctorhub.model.UserBuilder;
import org.slf4j.LoggerFactory;

/**
 * Unified interface for user registration and login for client
 * @author Miranda
 */

public class RegistrationService {

    private static final org.slf4j.Logger LOGGER = LoggerFactory.getLogger(RegistrationService.class);

    private final RegistrationValidator registrationValidator;
    private final PasswordService passwordService;
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final EmailService emailService;



    public RegistrationService(RegistrationValidator registrationValidator, PasswordService passwordService, UserRepository userRepository, UserRoleRepository userRoleRepository, UserService userService, EmailService emailService) {
        this.registrationValidator = registrationValidator;
        this.passwordService = passwordService;
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.emailService = emailService;
    }

    public boolean createUser(String email, String passwordHash, String instId, String firstName, String lastName) {
        int roleId = userRoleRepository.getRoleId(instId);
        User user = new UserBuilder().addEmail(email).addPasswordHash(passwordHash).addFirstName(firstName).addLastName(lastName).addRoleId(roleId).build();
        if (userRepository.insertNewUser(user)) {
            LOGGER.info("Successfully inserted new user with inst id: {} and email: {} ", instId, email);
            return true;
        }
        LOGGER.warn("Insertion failed for user with inst id: {} and email {} ", instId, email);
        return false;
    }








}
