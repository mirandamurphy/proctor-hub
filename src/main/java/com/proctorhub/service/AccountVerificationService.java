package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;

import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;

@Dependent
public class AccountVerificationService {

    private final UserRepository userRepository;
    private final TokenValidationService tokenValidationService;

    @Inject
    public AccountVerificationService(UserRepository userRepository, TokenValidationService tokenValidationService) {
        this.userRepository = userRepository;
        this.tokenValidationService = tokenValidationService;
    }

    public void authenticateAccount(String instId, String enteredToken, String token) {
        tokenValidationService.validateEmailTokenInput(enteredToken, token);
        userRepository.markVerified(instId);
    }
}
