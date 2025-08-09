package com.example.exception;

public class InvalidMobileNumberException extends RuntimeException {
    public InvalidMobileNumberException() {
        super(" Invalid mobile number. Must be 10 digits. ");
    }
}
