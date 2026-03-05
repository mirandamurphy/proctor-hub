package com.proctorhub.exceptions;

public class DataInsertException extends RuntimeException {
    public DataInsertException(String message, Exception exception) {
        super(message);
    }
}
