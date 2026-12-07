package com.scm.scm20.helpers;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
    public ResourceNotFoundException() {
        super("RESOURCE_NOT_FOUND");
    }
}
