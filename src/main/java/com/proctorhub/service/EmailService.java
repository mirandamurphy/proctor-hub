package com.proctorhub.service;

import com.proctorhub.util.AuthTokenGenerator;
import com.proctorhub.util.ValidationUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Mock email send to user
 * @author Miranda
 */
public class EmailService {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmailService.class);

    public String sendVerificationEmail(String email) {
        if (!ValidationUtils.emailPatternMatches(email)) {
            LOGGER.warn("Attempted to generate email token for email: {} that is invalid ", email);
            throw new IllegalArgumentException("Invalid email");
        }

        String emailToken = AuthTokenGenerator.generateEmailToken();
        LOGGER.info("[SYSTEM] Sending verification to email to {} .... ", email);
        LOGGER.info("---------------------------------------------------------");
        LOGGER.info("[MOCK EMAIL] To: {} \n From: ProctorHub \n Your verification code is: {} \n Please enter this to verify your account.", email, emailToken);
        return emailToken;
    }

}
