package com.ngo.profile.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaxDetailsResponse {

    private Long id;

    private String panNumber;

    private String panHolderName;

    private String panFile;

    private Boolean gstAvailable;

    private String gstNumber;

    private LocalDate gstRegistrationDate;

    private String gstCertificate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}