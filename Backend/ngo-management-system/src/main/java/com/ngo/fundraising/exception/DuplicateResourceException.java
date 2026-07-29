package com.ngo.fundraising.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when an operation would violate a uniqueness constraint —
 * for example, creating a campaign with a campaign code that already
 * exists, or recording a donation with a transaction ID that has
 * already been used. Translated to {@code 409 CONFLICT} by
 * {@code FundraisingExceptionHandler}.
 */
public class DuplicateResourceException extends FundraisingException {

    public DuplicateResourceException(String message) {
        super(message, HttpStatus.CONFLICT);
    }

    public static DuplicateResourceException forField(String entityName, String field, Object value) {
        return new DuplicateResourceException(
                String.format("%s already exists with %s: %s", entityName, field, value));
    }
}
