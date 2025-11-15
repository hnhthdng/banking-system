package com.ecormerce.transactionservice.exception;

import com.ecormerce.transactionservice.exception.GlobalException;

public class ResourceNotFound extends GlobalException {

    public ResourceNotFound(String errorCode, String message) {
        super(errorCode, message);
    }
}