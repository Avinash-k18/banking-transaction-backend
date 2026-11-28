package com.avinash.bankingtransactionapi.exception;

public class DuplicateAccountNumberException extends RuntimeException {

    public DuplicateAccountNumberException(String message) {
        super(message);
    }
}