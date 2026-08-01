package com.ngo.fundraising.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Standard, uniform envelope used by the Fundraising Campaign module's
 * exception handling to report errors, mirroring the shape of
 * {@code com.ngo.profile.common.ApiResponse} and
 * {@code com.ngo.event.common.ApiResponse} so that API consumers see an
 * identical error contract regardless of which module served the
 * request.
 *
 * <p>Success responses in this module return the resource DTO directly
 * (consistent with the existing controller convention); this envelope
 * is populated for error responses only, via
 * {@code FundraisingExceptionHandler}.</p>
 *
 * @param <T> the type of the payload carried on success
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    private boolean success;

    private String message;

    private T data;

    private List<String> errors;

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
