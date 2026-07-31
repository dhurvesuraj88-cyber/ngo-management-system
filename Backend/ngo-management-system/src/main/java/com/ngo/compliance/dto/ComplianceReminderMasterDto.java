package com.ngo.compliance.dto;

import com.ngo.compliance.entity.enums.ReminderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComplianceReminderMasterDto {
    private Long reminderId;

    @NotNull(message = "compliance id is required")
    private Long complianceId;

    @NotNull(message = "reminder days is required")
    private Integer reminderDays;

    private LocalDate reminderDate;
    private String notificationType;
    private ReminderStatus reminderStatus;
    private String sentTo;
    private LocalDateTime createdDate;
}
