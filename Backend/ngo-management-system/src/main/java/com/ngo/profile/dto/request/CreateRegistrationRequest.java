package com.ngo.profile.dto.request;

import com.ngo.profile.entity.enums.RegistrationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateRegistrationRequest {

    @NotNull(message = "Registration type is required")
    private RegistrationType registrationType;

    @NotBlank(message = "Registration number is required")
    private String registrationNumber;

    @NotNull(message = "Registration date is required")
    private LocalDate registrationDate;

    @NotBlank(message = "Issuing authority is required")
    private String issuingAuthority;

    private LocalDate validTill;

    private String certificatePath;
}