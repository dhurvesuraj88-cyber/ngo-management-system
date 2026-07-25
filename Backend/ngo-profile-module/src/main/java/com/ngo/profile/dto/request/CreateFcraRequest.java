package com.ngo.profile.dto.request;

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
public class CreateFcraRequest {

    @NotNull(message = "FCRA availability is required")
    private Boolean hasFcra;

    private String fcraNumber;

    private LocalDate registrationDate;

    private LocalDate expiryDate;

    private String designatedBank;

    private String branchName;

    private String accountNumber;

    private String swiftCode;

    private String certificate;
}