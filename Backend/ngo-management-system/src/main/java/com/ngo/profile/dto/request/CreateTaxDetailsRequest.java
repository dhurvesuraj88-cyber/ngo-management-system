package com.ngo.profile.dto.request;

import jakarta.validation.constraints.NotBlank;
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
public class CreateTaxDetailsRequest {

    @NotBlank(message = "PAN number is required")
    private String panNumber;

    @NotBlank(message = "PAN holder name is required")
    private String panHolderName;

    private String panFile;

    private Boolean gstAvailable;

    private String gstNumber;

    private LocalDate gstRegistrationDate;

    private String gstCertificate;
}