package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;
import com.proctorhub.dao.UserRoleRepository;
import com.proctorhub.model.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;

/**
 * Unified interface for user registration and login for client
 * @author Miranda
 */

@Dependent
public class RegistrationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(RegistrationService.class);

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;

    @Inject
    public RegistrationService(UserRepository userRepository, UserRoleRepository userRoleRepository) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
    }

    public boolean createUser(String email, String passwordHash, String instId, String firstName, String lastName) {
        int roleId = userRoleRepository.findRoleId(instId);
        User user = new User.UserBuilder()
                .email(email)
                .passwordHash(passwordHash)
                .firstName(firstName)
                .lastName(lastName)
                .instId(instId)
                .roleId(roleId)
                .build();
        if (userRepository.insertUser(user)) {
            LOGGER.info("Successfully inserted new user with inst id: {} and email: {} ", instId, email);
            return true;
        }
        LOGGER.warn("Insertion failed for user with inst id: {} and email {} ", instId, email);
        return false;
    }








}
