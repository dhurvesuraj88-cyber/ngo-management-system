package com.ngo.volunteer.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerCertificateResponse {

    private Long certificateId;

    private Long volunteerId;

    private String certificateName;

    private String certificateType;
    // Training, Appreciation, Participation, Achievement

    private String issuingOrganization;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    private String certificateNumber;

    private String certificateFile;
    // File Path / URL

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}