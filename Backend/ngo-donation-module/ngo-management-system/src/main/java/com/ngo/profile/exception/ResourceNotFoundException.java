package com.ngo.profile.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when a requested entity (NGO, registration, tax detail, bank
 * account, branch, etc.) cannot be located by its identifier.
 * Translated to {@code 404 NOT FOUND} by the global exception handler.
 */
public class ResourceNotFoundException extends NgoProfileException {

    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }

    public static ResourceNotFoundException forEntity(String entityName, Object identifier) {
        return new ResourceNotFoundException(
                String.format("%s not found with identifier: %s", entityName, identifier));
    }
}
