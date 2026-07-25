package com.ngo.profile.exception;

import org.springframework.http.HttpStatus;

/**
 * Raised when a request is well-formed and passes field-level validation,
 * but violates a domain/business rule enforced in the service layer
 * (e.g. attempting to deactivate an NGO's only bank account, or
 * submitting FCRA details without an active 12A/80G record).
 * Translated to {@code 422 UNPROCESSABLE ENTITY} by the global
 * exception handler.
 */
public class BusinessRuleViolationException extends NgoProfileException {

    public BusinessRuleViolationException(String message) {
        super(message, HttpStatus.UNPROCESSABLE_ENTITY);
    }
}
