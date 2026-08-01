package com.ngo.beneficiary.dto.request;

import java.time.LocalDate;

import com.ngo.beneficiary.entity.BeneficiaryStatus;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeneficiaryRegistrationRequest {

    @NotBlank(message = "BeneficiaryCode is required")
    private String beneficiaryCode;

    @NotBlank(message = "FirstName is required")
    private String firstName;

    @NotBlank(message = "LastName is required")
    private String lastName;

    private String gender;

    private LocalDate dateOfBirth;

    @NotBlank(message = "ContactNumber is required")
    private String contactNumber;

    private String alternateNumber;

    private String email;

    private String address;

    private String city;

    private String state;

    private String country;

    private String postalCode;

    private String category;

    private LocalDate registrationDate;

    private BeneficiaryStatus status;

    private String remarks;
}
