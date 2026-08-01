package com.ngo.fundraising.exception;

import org.springframework.http.HttpStatus;

/**
 * Root exception type for all business/application-level errors raised
 * within the Fundraising Campaign module. Concrete subclasses carry the
 * {@link HttpStatus} that {@code FundraisingExceptionHandler} should
 * translate them into, keeping HTTP-status decisions defined once,
 * alongside the exception that represents the condition, rather than
 * scattered across catch blocks — mirroring
 * {@code com.ngo.event.exception.EventManagementException}.
 */
public abstract class FundraisingException extends RuntimeException {

    private final HttpStatus httpStatus;

    protected FundraisingException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
