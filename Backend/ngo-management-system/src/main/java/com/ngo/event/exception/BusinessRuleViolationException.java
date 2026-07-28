package com.ngo.event.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when a request is well-formed and passes field-level validation,
 * but violates a domain/business rule enforced in the service layer
 * (e.g. registering for an event past its registration deadline, or
 * recording attendance for a cancelled registration). Translated to
 * {@code 422 UNPROCESSABLE ENTITY} by {@code EventExceptionHandler}.
 */
public class BusinessRuleViolationException extends EventManagementException {

    public BusinessRuleViolationException(String message) {
        super(message, HttpStatus.UNPROCESSABLE_ENTITY);
    }
}
