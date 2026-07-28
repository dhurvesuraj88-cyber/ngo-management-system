package com.ngo.event.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateFeedbackRequest {

    @NotBlank(message = "Participant name is required")
    @Size(max = 150)
    private String participantName;

    @NotNull(message = "Overall rating is required")
    @Min(value = 1, message = "Overall rating must be between 1 and 5")
    @Max(value = 5, message = "Overall rating must be between 1 and 5")
    private Integer overallRating;

    @Min(value = 1, message = "Venue rating must be between 1 and 5")
    @Max(value = 5, message = "Venue rating must be between 1 and 5")
    private Integer venueRating;

    @Min(value = 1, message = "Management rating must be between 1 and 5")
    @Max(value = 5, message = "Management rating must be between 1 and 5")
    private Integer managementRating;

    @Min(value = 1, message = "Speaker rating must be between 1 and 5")
    @Max(value = 5, message = "Speaker rating must be between 1 and 5")
    private Integer speakerRating;

    private String comments;

    private LocalDate submittedDate;
}
