package com.proctorhub.service;

import com.proctorhub.util.AuthTokenGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EmailService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailService.class);

    public static String sendVerificationEmail(String email){
       String emailToken =  AuthTokenGenerator.generateEmailToken();
       LOGGER.info("Sending email to {} .... ", email);
       LOGGER.info("Email Token: {}", emailToken);
       return emailToken;
    }

}
