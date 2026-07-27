package com.ngo.profile.dto.response;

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
public class FcraResponse {

    private Long id;

    private Boolean hasFcra;

    private String fcraNumber;

    private LocalDate registrationDate;

    private LocalDate expiryDate;

    private String designatedBank;

    private String branchName;

    private String accountNumber;

    private String swiftCode;

    private String certificate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}