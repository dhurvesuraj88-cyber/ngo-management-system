package com.ngo.profile.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when an operation would violate a uniqueness constraint —
 * for example, registering an NGO with a PAN or registration number
 * that already exists. Translated to {@code 409 CONFLICT} by the
 * global exception handler.
 */
public class DuplicateResourceException extends NgoProfileException {

    public DuplicateResourceException(String message) {
        super(message, HttpStatus.CONFLICT);
    }

    public static DuplicateResourceException forField(String entityName, String field, Object value) {
        return new DuplicateResourceException(
                String.format("%s already exists with %s: %s", entityName, field, value));
    }
}
