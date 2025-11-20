package com.serviciosrchamba.ec.paymentinitiationservice.application.exception;

public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
