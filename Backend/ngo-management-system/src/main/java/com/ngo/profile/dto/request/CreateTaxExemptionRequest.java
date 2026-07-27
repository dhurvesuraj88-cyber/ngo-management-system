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
public class CreateTaxExemptionRequest {

    private String registration12A;

    private LocalDate registrationDate12A;

    private LocalDate expiryDate12A;

    private String certificate12A;

    private String registration80G;

    private LocalDate registrationDate80G;

    private LocalDate expiryDate80G;

    private String certificate80G;
}