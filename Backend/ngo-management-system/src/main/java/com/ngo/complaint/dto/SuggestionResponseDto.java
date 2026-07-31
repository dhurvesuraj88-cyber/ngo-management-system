package com.ngo.complaint.dto;

import com.ngo.complaint.enums.SuggestionStatus;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuggestionResponseDto {

    @NotNull(message = "Status is required")
    private SuggestionStatus status;

    private String committeeResponse;
}
