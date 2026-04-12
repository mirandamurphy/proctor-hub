package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;

public class AccountVerificationService {

    private final UserRepository userRepository;
    private final TokenValidationService tokenValidationService;

    public AccountVerificationService(UserRepository userRepository, TokenValidationService tokenValidationService) {
        this.userRepository = userRepository;
        this.tokenValidationService = tokenValidationService;
    }


    public void authenticateAccount(String instId, String enteredToken, String token) {
        tokenValidationService.validateEmailTokenInput(enteredToken, token);
        userRepository.updateVerificationStatus(instId);
    }
}
