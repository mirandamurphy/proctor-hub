package com.proctorhub.exceptions;

public class DataAccessException extends RuntimeException {
    public DataAccessException(String message, Exception exception) {
        super(message);
    }
}
