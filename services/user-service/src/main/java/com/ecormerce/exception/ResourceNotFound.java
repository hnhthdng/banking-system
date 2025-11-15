package com.ecormerce.exception;

public class ResourceNotFound extends GlobalException{

    public ResourceNotFound() {
        super("Resource not found on the server", GlobalError.NOT_FOUND);
    }

    public ResourceNotFound(String message) {
        super(message, GlobalError.NOT_FOUND);
    }
}