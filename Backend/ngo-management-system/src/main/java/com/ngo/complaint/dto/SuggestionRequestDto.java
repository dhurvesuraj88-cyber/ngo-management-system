package com.ngo.complaint.dto;

import com.ngo.complaint.enums.SuggestionCategory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SuggestionRequestDto {

    @NotBlank(message = "Title is required")
    private String title;

    private String submitterName;
    private String submitterEmail;
    private Boolean isAnonymous;

    @NotNull(message = "Category is required")
    private SuggestionCategory category;

    @NotBlank(message = "Description is required")
    private String description;

    private String impactAssessment;
}
