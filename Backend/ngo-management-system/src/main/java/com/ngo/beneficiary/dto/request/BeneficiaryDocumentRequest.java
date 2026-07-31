package com.ngo.beneficiary.dto.request;

import java.time.LocalDate;

import com.ngo.beneficiary.entity.DocumentStatus;
import com.ngo.beneficiary.entity.DocumentType;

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
public class BeneficiaryDocumentRequest {

    @NotNull(message = "Beneficiary ID is required")
    private Long beneficiaryId;

    @NotNull(message = "DocumentType is required")
    private DocumentType documentType;

    @NotBlank(message = "DocumentNumber is required")
    private String documentNumber;

    private String documentFilePath;

    private LocalDate issueDate;

    private LocalDate expiryDate;

    private DocumentStatus verificationStatus;

    private String remarks;
}
