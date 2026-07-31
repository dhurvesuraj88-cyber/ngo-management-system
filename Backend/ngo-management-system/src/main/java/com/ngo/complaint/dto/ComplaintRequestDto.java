package com.ngo.complaint.dto;

import java.time.LocalDate;

import com.ngo.complaint.enums.ComplaintCategory;
import com.ngo.complaint.enums.ComplaintPriority;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplaintRequestDto {

    private String complainantName;
    private String contactEmail;
    private String contactPhone;
    private Boolean isAnonymous;

    @NotNull(message = "Category is required")
    private ComplaintCategory category;

    @NotNull(message = "Priority is required")
    private ComplaintPriority priority;

    private String department;

    @NotBlank(message = "Subject is required")
    private String subject;

    @NotBlank(message = "Description is required")
    private String description;

    private String attachmentUrl;
    private LocalDate targetResolutionDate;
    private String assignedTo;
}
