package com.ngo.profile.dto.request;

import com.ngo.profile.entity.enums.RegistrationType;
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
public class UpdateRegistrationRequest {

    private RegistrationType registrationType;

    private String registrationNumber;

    private LocalDate registrationDate;

    private String issuingAuthority;

    private LocalDate validTill;

    private String certificatePath;
}