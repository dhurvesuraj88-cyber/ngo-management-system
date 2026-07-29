package com.ngo.volunteer.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VolunteerCertificateRequest {

    private Long volunteerId;

    private String certificateName;

    private String certificateType;
    // Training, Appreciation, Participation, Achievement

    private String issuingOrganization;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    private String certificateNumber;

    private String certificateFile;
    // File path or URL

    private String remarks;

}