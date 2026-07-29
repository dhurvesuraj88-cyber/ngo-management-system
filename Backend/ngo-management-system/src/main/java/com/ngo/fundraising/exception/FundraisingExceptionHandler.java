package com.ngo.fundraising.exception;

import com.ngo.fundraising.common.ApiResponse;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Exception handler scoped exclusively to controllers in
 * {@code com.ngo.fundraising.controller}, translating this module's
 * {@link FundraisingException} hierarchy into the same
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
 * catch-all, nor with {@code com.ngo.event.exception.EventExceptionHandler}
 * which is scoped identically for its own module.</p>
 */
@Order(0)
@RestControllerAdvice(basePackages = "com.ngo.fundraising.controller")
public class FundraisingExceptionHandler {

    @ExceptionHandler(FundraisingException.class)
    public ResponseEntity<ApiResponse<Object>> handleFundraisingException(FundraisingException ex) {
        return ResponseEntity.status(ex.getHttpStatus())
                .body(ApiResponse.error(ex.getMessage()));
    }
}
