package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;

/**
 * Service for verifying user accounts using token validation.
 */
@Dependent
public class AccountVerificationService {

    private final UserRepository userRepository;
    private final TokenValidator tokenValidator;

    /**
     * @param userRepository repository for user persistence operations
     * @param tokenValidator validator for verification tokens
     */
    @Inject
    public AccountVerificationService(UserRepository userRepository, TokenValidator tokenValidator) {
        this.userRepository = userRepository;
        this.tokenValidator = tokenValidator;
    }

    /**
     * Validates the entered token and marks the account as verified.
     *
     * @param instId the user's institution ID
     * @param enteredToken the token entered by the user
     * @param token the expected verification token
     */
    public void markAccountVerified(String instId, String enteredToken, String token) {
        tokenValidator.validateVerificationToken(enteredToken, token);
        userRepository.markVerified(instId);
    }
}
