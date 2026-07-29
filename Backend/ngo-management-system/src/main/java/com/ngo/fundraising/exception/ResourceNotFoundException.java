package com.ngo.fundraising.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when a requested entity (campaign, donation, QR payment
 * configuration, or social sharing record) cannot be located by its
 * identifier. Translated to {@code 404 NOT FOUND} by
 * {@code FundraisingExceptionHandler}.
 */
public class ResourceNotFoundException extends FundraisingException {

    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }

    public static ResourceNotFoundException forEntity(String entityName, Object identifier) {
        return new ResourceNotFoundException(
                String.format("%s not found with identifier: %s", entityName, identifier));
    }
}
