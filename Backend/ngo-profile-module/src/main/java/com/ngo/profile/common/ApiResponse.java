package com.ngo.profile.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Standard, uniform envelope for every REST response returned by this
 * module. Ensures all controllers — regardless of which developer wrote
 * them — return a consistent, predictable payload shape to API consumers.
 *
 * <p>Success responses populate {@code data}; error responses populate
 * {@code errors} and omit {@code data}, thanks to
 * {@link JsonInclude.Include#NON_NULL}.</p>
 *
 * @param <T> the type of the payload carried on success
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    /**
     * Indicates whether the request completed successfully.
     */
    private boolean success;

    /**
     * Human-readable summary of the outcome (e.g. "NGO created successfully").
     */
    private String message;

    /**
     * The response payload. Absent (and omitted from the JSON body) on error.
     */
    private T data;

    /**
     * Field-level or general error details. Absent (and omitted from the
     * JSON body) on success.
     */
    private List<String> errors;

    /**
     * Server timestamp at which the response was constructed, for
     * traceability and client-side logging.
     */
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    public static <T> ApiResponse<T> success(String message, T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .message(message)
                .build();
    }

    public static <T> ApiResponse<T> error(String message, List<String> errors) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .errors(errors)
                .build();
    }

    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .message(message)
                .build();
    }
}
