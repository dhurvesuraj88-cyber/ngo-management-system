package com.ngo.event.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when a requested entity (event, invitation, registration,
 * attendance record, feedback, or expense) cannot be located by its
 * identifier. Translated to {@code 404 NOT FOUND} by
 * {@code EventExceptionHandler}.
 */
public class ResourceNotFoundException extends EventManagementException {

    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }

    public static ResourceNotFoundException forEntity(String entityName, Object identifier) {
        return new ResourceNotFoundException(
                String.format("%s not found with identifier: %s", entityName, identifier));
    }
}
