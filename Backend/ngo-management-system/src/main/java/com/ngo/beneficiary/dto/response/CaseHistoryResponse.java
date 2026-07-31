package com.ngo.beneficiary.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.beneficiary.entity.CaseStatus;
import com.ngo.beneficiary.entity.CaseType;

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
public class CaseHistoryResponse {

    private Long caseId;

    private Long beneficiaryId;

    private String caseTitle;

    private String caseDescription;

    private LocalDate caseDate;

    private CaseType caseType;

    private CaseStatus caseStatus;

    private String handledBy;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
