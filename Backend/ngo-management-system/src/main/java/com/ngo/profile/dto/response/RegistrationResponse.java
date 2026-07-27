package com.ngo.profile.dto.response;

import com.ngo.profile.entity.enums.RegistrationType;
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
public class RegistrationResponse {

    private Long id;

    private RegistrationType registrationType;

    private String registrationNumber;

    private LocalDate registrationDate;

    private String issuingAuthority;

    private LocalDate validTill;

    private String certificatePath;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}