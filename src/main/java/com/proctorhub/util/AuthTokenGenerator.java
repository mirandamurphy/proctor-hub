package com.proctorhub.util;

import java.security.SecureRandom;
import java.util.Base64;

/**
 * This class generates secure authentication tokens using Base64 Encoding
 * @author Miranda
 */
public class AuthTokenGenerator {

        private static final SecureRandom secureRandom = new SecureRandom();
        private static final Base64.Encoder base64Encoder = Base64.getUrlEncoder();

        public static String generateVerificationToken(){
            byte[] randomBytes = new byte[4];
            secureRandom.nextBytes(randomBytes);
            return base64Encoder.encodeToString(randomBytes);
        }
    }



