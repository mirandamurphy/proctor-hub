package com.proctorhub.util;

import java.security.SecureRandom;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * This class generates secure authentication tokens using Base64 Encoding
 * @author Miranda
 */
public class AuthTokenGenerator {

        private static final SecureRandom secureRandom = new SecureRandom();
        private static final Base64.Encoder base64Encoder = Base64.getUrlEncoder();
        private static final Logger LOGGER = LoggerFactory.getLogger(AuthTokenGenerator.class);

        // generates random String token that can be safely used in HTTP url
        public static String generateURLToken () {
            byte[] randomBytes = new byte[20];
            secureRandom.nextBytes(randomBytes);
            return base64Encoder.encodeToString(randomBytes);
        }

        // generates a smaller String token that user can input to validate email/account
        public static String generateEmailToken(){
            byte[] randomBytes = new byte[4];
            secureRandom.nextBytes(randomBytes);
            return base64Encoder.encodeToString(randomBytes);
        }
    }



