package com.ngo.beneficiary.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ngo.beneficiary.entity.DocumentStatus;
import com.ngo.beneficiary.entity.DocumentType;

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
public class BeneficiaryDocumentResponse {

    private Long documentId;

    private Long beneficiaryId;

    private DocumentType documentType;

    private String documentNumber;

    private String documentFilePath;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    private DocumentStatus verificationStatus;

    private String remarks;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
