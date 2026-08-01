package com.ngo.complaint.dto;

import java.time.LocalDate;

import com.ngo.complaint.enums.ComplaintStatus;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResolutionUpdateRequestDto {

    @NotNull(message = "New status is required")
    private ComplaintStatus status;

    private String assignedTo;
    private LocalDate targetResolutionDate;
    private String notes;
    private String performedBy;
    private String resolutionSummary;
    private Integer satisfactionRating;
    private String feedbackComments;
}
