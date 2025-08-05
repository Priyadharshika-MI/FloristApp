package com.florist.exception;

public class FloristNotFoundException extends RuntimeException {
    public FloristNotFoundException(String message) {
        super(message);
    }
}
