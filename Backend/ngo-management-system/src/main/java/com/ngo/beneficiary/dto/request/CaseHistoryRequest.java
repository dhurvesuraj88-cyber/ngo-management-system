package com.ngo.beneficiary.dto.request;

import java.time.LocalDate;

import com.ngo.beneficiary.entity.CaseStatus;
import com.ngo.beneficiary.entity.CaseType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CaseHistoryRequest {

    @NotNull(message = "Beneficiary ID is required")
    private Long beneficiaryId;

    @NotBlank(message = "CaseTitle is required")
    private String caseTitle;

    private String caseDescription;

    private LocalDate caseDate;

    private CaseType caseType;

    private CaseStatus caseStatus;

    private String handledBy;

    private String remarks;
}
