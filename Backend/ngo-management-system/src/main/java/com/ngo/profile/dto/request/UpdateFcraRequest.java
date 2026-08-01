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
public class UpdateFcraRequest {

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