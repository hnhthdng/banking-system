package com.ecormerce.transactionservice.exception;

import com.ecormerce.transactionservice.exception.GlobalException;

public class AccountStatusException extends GlobalException {
    public AccountStatusException(String errorMessage) {
        super(errorMessage, GlobalErrorCode.BAD_REQUEST);
    }
}