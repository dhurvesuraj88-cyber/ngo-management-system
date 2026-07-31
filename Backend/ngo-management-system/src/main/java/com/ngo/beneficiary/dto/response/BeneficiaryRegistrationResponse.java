package com.ngo.beneficiary.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.beneficiary.entity.BeneficiaryStatus;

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
public class BeneficiaryRegistrationResponse {

    private Long beneficiaryId;

    private String beneficiaryCode;

    private String firstName;

    private String lastName;

    private String gender;

    private LocalDate dateOfBirth;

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

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
