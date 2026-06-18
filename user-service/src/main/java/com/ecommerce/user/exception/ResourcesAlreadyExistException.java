package com.ecommerce.user.exception;

public class ResourcesAlreadyExistException extends RuntimeException {
    public ResourcesAlreadyExistException(String message) {
        super(message);
    }
}
