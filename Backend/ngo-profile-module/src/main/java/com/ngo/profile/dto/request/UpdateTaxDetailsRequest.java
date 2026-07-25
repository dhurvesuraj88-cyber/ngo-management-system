package com.ngo.profile.dto.request;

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
public class UpdateTaxDetailsRequest {

    private String panNumber;

    private String panHolderName;

    private String panFile;

    private Boolean gstAvailable;

    private String gstNumber;

    private LocalDate gstRegistrationDate;

    private String gstCertificate;
}