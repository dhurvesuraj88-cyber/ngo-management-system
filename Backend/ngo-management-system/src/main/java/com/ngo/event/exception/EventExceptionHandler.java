package com.ngo.event.exception;

import com.ngo.event.common.ApiResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Exception handler scoped exclusively to controllers in
 * {@code com.ngo.event.controller}, translating this module's
 * {@link EventManagementException} hierarchy into the same
 * {@link ApiResponse} envelope shape used by the rest of the application.
 *
 * <p>Deliberately scoped (via {@code basePackages}) rather than global:
 * generic, framework-level exceptions (validation failures, malformed
 * JSON, data-integrity violations, and any other unhandled exception)
 * are already normalized for every controller in the application —
 * including these — by the pre-existing, unscoped
 * {@code com.ngo.profile.exception.GlobalExceptionHandler}. Spring
 * resolves {@code @ExceptionHandler} methods by the closest match in the
 * exception's type hierarchy across all applicable advice beans, so this
 * handler only needs to add cases for the exception types that are new
 * in this module; it does not re-declare or conflict with the existing
 * catch-alls.</p>
 */
@Order(0)
@RestControllerAdvice(basePackages = "com.ngo.event.controller")
public class EventExceptionHandler {

    @ExceptionHandler(EventManagementException.class)
    public ResponseEntity<ApiResponse<Object>> handleEventManagementException(EventManagementException ex) {
        return ResponseEntity.status(ex.getHttpStatus())
                .body(ApiResponse.error(ex.getMessage()));
    }
}
