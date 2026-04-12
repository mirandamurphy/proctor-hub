package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;
import com.proctorhub.dao.UserRoleRepository;
import com.proctorhub.util.ValidationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;

@Dependent
public class RegistrationValidator {
    private static final Logger LOGGER = LoggerFactory.getLogger(RegistrationValidator.class);

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;

    @Inject
    public RegistrationValidator(UserRepository userRepository, UserRoleRepository userRoleRepository) {
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
    }

    public void validateInput(String instId, String email, String firstName, String lastName, String password, String confirmPassword) {
        if (!userRoleRepository.instIdExists(instId)) {
            LOGGER.warn("Registration attempt with invalid inst id {}", instId);
            throw new IllegalArgumentException("Institution ID is invalid");
        }

        if (!ValidationUtils.emailMatchesPattern(email)) {
            LOGGER.warn("Registration attempt with invalid email format");
            throw new IllegalArgumentException("Email is invalid");
        }

        if (userRepository.emailExists(email)) {
            LOGGER.warn("Registration attempt with email already registered to an account");
            throw new IllegalArgumentException("Email already registered to an account");
        }

        if (ValidationUtils.isNameNullOrEmpty(firstName)) {
            LOGGER.warn("Registration attempt with empty First Name");
            throw new IllegalArgumentException("You must enter a first name");
        }

        if (ValidationUtils.isNameNullOrEmpty(lastName)) {
            LOGGER.warn("Registration attempt with empty Last Name");
            throw new IllegalArgumentException("You must enter a last name");
        }

        if (!ValidationUtils.doPasswordsMatch(password, confirmPassword)) {
            LOGGER.warn("Registration attempt with passwords that do not match");
            throw new IllegalArgumentException("Passwords do not match");
        }
    }


}
