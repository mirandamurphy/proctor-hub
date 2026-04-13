package com.proctorhub.util;

import java.security.SecureRandom;
import java.util.Base64;

/**
 * Generates secure authentication tokens
 * @author Miranda
 */
public class AuthTokenGenerator {

        private static final SecureRandom secureRandom = new SecureRandom();
        private static final Base64.Encoder base64Encoder = Base64.getUrlEncoder();

    /**
     * Generates secure tokens using the Base64 encoding scheme.
     * @return randomly generated verification token
     */
    public static String generateVerificationToken(){
            byte[] randomBytes = new byte[4];
            secureRandom.nextBytes(randomBytes);
            return base64Encoder.encodeToString(randomBytes);
        }
    }



