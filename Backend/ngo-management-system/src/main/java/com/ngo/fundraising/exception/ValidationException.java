package com.ngo.fundraising.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when a request is well-formed and passes field-level Jakarta
 * Validation, but violates a domain/business rule enforced in the
 * service layer (e.g. updating a campaign's goal to an amount lower
 * than what has already been raised). Translated to
 * {@code 422 UNPROCESSABLE ENTITY} by {@code FundraisingExceptionHandler}.
 */
public class ValidationException extends FundraisingException {

    public ValidationException(String message) {
        super(message, HttpStatus.UNPROCESSABLE_ENTITY);
    }
}
