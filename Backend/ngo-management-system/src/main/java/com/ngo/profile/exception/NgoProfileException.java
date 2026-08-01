package com.ngo.profile.exception;

import org.springframework.http.HttpStatus;

/**
 * Root exception type for all business/application-level errors raised
 * within the NGO Profile module. Concrete subclasses carry the
 * {@link HttpStatus} that {@code GlobalExceptionHandler} should translate
 * them into, keeping HTTP-status decisions defined once, alongside the
 * exception that represents the condition, rather than scattered across
 * catch blocks.
 */
public abstract class NgoProfileException extends RuntimeException {

    private final HttpStatus httpStatus;

    protected NgoProfileException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
