package com.ngo.event.exception;

import org.springframework.http.HttpStatus;

/**
 * Root exception type for all business/application-level errors raised
 * within the Event Management module. Concrete subclasses carry the
 * {@link HttpStatus} that {@code EventExceptionHandler} should translate
 * them into, keeping HTTP-status decisions defined once, alongside the
 * exception that represents the condition, rather than scattered across
 * catch blocks — mirroring {@code com.ngo.profile.exception.NgoProfileException}.
 */
public abstract class EventManagementException extends RuntimeException {

    private final HttpStatus httpStatus;

    protected EventManagementException(String message, HttpStatus httpStatus) {
        super(message);
        this.httpStatus = httpStatus;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
}
