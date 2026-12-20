package com.ecom.customerservice.exception;

public class CustomerAlreadyExistsWithEmailException extends RuntimeException {
    public CustomerAlreadyExistsWithEmailException(String email) {
        super("A customer is already exists with email: " + email);
    }
}
