package com.proctorhub.service;

import com.proctorhub.util.AuthTokenGenerator;
import com.proctorhub.util.ValidationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmailService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailService.class);

    public static String sendVerificationEmail(String email){
        if(!ValidationUtils.emailPatternMatches(email)){
            LOGGER.warn("Attempted to generate email token for email: {} that is invalid ", email);
            throw new IllegalArgumentException("Invalid password");
        }

       String emailToken =  AuthTokenGenerator.generateEmailToken();
       LOGGER.info("Sending email to {} .... ", email);
       LOGGER.info("Email Token: {}", emailToken);
       return emailToken;
    }

}
