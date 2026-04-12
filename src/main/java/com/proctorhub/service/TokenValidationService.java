package com.proctorhub.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

public class TokenValidationService {
    private static final Logger LOGGER = LoggerFactory.getLogger(TokenValidationService.class);


    public void validateEmailTokenInput(String enteredToken, String token) {
        if (!Objects.equals(enteredToken, token)) {
            LOGGER.warn("Account verification tokens do not match");
            throw new IllegalArgumentException("Incorrect code. \nPlease request a new one.");
        }
    }
}
