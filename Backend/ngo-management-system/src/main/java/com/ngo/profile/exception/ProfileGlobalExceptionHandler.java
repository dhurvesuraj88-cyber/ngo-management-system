package com.ngo.profile.exception;

import com.ngo.profile.common.ApiResponse;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Centralized exception handler for the entire NGO Profile module.
 *
 * <p>Every exception thrown from a controller or bubbling up from the
 * service layer is translated here into a single, consistent
 * {@link ApiResponse} envelope with the appropriate HTTP status — so
 * consumers of {@code /api/ngo-profile} never have to deal with
 * differently-shaped error bodies depending on which code path failed.</p>
 *
 * <p>Extends {@link ResponseEntityExceptionHandler} to also normalize the
 * standard Spring MVC exceptions (malformed JSON, type mismatches, etc.)
 * into the same envelope.</p>
 */
@RestControllerAdvice
public class ProfileGlobalExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Handles all module-specific business exceptions, using the HTTP
     * status carried by the exception itself.
     */
    @ExceptionHandler(NgoProfileException.class)
    public ResponseEntity<ApiResponse<Object>> handleNgoProfileException(NgoProfileException ex) {
        return ResponseEntity.status(ex.getHttpStatus())
                .body(ApiResponse.error(ex.getMessage()));
    }

    /**
     * Handles Jakarta Bean Validation failures on method parameters
     * annotated with {@code @Validated} (e.g. path/query parameters),
     * as opposed to {@code @Valid} request bodies, which are handled
     * by {@link #handleMethodArgumentNotValid}.
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleConstraintViolation(ConstraintViolationException ex) {
        List<String> errors = ex.getConstraintViolations().stream()
                .map(this::formatConstraintViolation)
                .collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Validation failed", errors));
    }

    /**
     * Handles database-level integrity violations (e.g. unique constraint
     * breaches that slip past service-level checks due to a race
     * condition) so the client still receives a clean, structured error
     * instead of a raw SQL exception.
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.error("The request could not be completed due to a data integrity constraint."));
    }

    /**
     * Catch-all safety net for any unanticipated exception. Never leaks
     * internal stack traces or messages to the client; the underlying
     * cause is still logged server-side via the parent handler / logging
     * framework.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleUnexpectedException(Exception ex) {
        logger.error("Unhandled exception occurred", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("An unexpected error occurred. Please contact support."));
    }

    // ------------------------------------------------------------------
    // Overrides from ResponseEntityExceptionHandler — normalizes built-in
    // Spring MVC exceptions into the same ApiResponse envelope.
    // ------------------------------------------------------------------

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

        List<String> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(this::formatFieldError)
                .collect(Collectors.toList());

        ApiResponse<Object> body = ApiResponse.error("Validation failed", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {

        ApiResponse<Object> body = ApiResponse.error("Malformed JSON request body.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Object>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        String message = String.format(
                "Invalid value '%s' for parameter '%s'.", ex.getValue(), ex.getName());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ApiResponse.error(message));
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    private String formatFieldError(FieldError fieldError) {
        return String.format("%s: %s", fieldError.getField(), fieldError.getDefaultMessage());
    }

    private String formatConstraintViolation(ConstraintViolation<?> violation) {
        String propertyPath = violation.getPropertyPath().toString();
        String field = propertyPath.contains(".")
                ? propertyPath.substring(propertyPath.lastIndexOf('.') + 1)
                : propertyPath;
        return String.format("%s: %s", field, violation.getMessage());
    }
}
