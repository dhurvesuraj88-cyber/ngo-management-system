package com.ngo.event.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when an operation would violate a uniqueness constraint —
 * for example, creating an event with an event code that already
 * exists, or registering the same participant email twice for the
 * same event. Translated to {@code 409 CONFLICT} by
 * {@code EventExceptionHandler}.
 */
public class DuplicateResourceException extends EventManagementException {

    public DuplicateResourceException(String message) {
        super(message, HttpStatus.CONFLICT);
    }

    public static DuplicateResourceException forField(String entityName, String field, Object value) {
        return new DuplicateResourceException(
                String.format("%s already exists with %s: %s", entityName, field, value));
    }
}
