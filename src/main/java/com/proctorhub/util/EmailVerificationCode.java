package com.proctorhub.util;

import java.util.Random;

public class EmailVerificationCode {

    public static int generateEmailToken(){
        Random random = new Random();
        // ensure number is between 1000 - 9999
        int regCode = 1000 + random.nextInt(9000);
        System.out.println(regCode);
        return regCode;
    }

}
