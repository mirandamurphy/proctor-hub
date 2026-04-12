package com.proctorhub.service;

import com.proctorhub.util.AuthTokenGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.enterprise.context.ApplicationScoped;


/**
 * Mock emails sent to user
 */

@ApplicationScoped
public class EmailService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailService.class);

    public String sendVerificationEmail(String email) {
        String token = AuthTokenGenerator.generateVerificationToken();
        LOGGER.info("[SYSTEM] Sending verification to email to {} .... ", email);
        LOGGER.info("---------------------------------------------------------");
        LOGGER.info("[MOCK EMAIL] To: {} \n From: ProctorHub \n Your verification code is: {} \n Please enter this to verify your account.", email, token);
        return token;
    }



}
