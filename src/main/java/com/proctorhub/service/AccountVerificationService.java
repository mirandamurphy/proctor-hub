package com.proctorhub.service;

import com.proctorhub.dao.UserRepository;
import javax.enterprise.context.Dependent;
import javax.inject.Inject;

@Dependent
public class AccountVerificationService {

    private final UserRepository userRepository;
    private final TokenValidator tokenValidator;

    @Inject
    public AccountVerificationService(UserRepository userRepository, TokenValidator tokenValidator) {
        this.userRepository = userRepository;
        this.tokenValidator = tokenValidator;
    }

    public void markAccountVerified(String instId, String enteredToken, String token) {
        tokenValidator.validateVerificationToken(enteredToken, token);
        userRepository.markVerified(instId);
    }
}
