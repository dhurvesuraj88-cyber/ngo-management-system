package com.ngo.beneficiary.service;


import java.util.List;

import com.ngo.beneficiary.dto.request.BeneficiaryDocumentRequest;
import com.ngo.beneficiary.dto.response.BeneficiaryDocumentResponse;

public interface BeneficiaryDocumentService {

    BeneficiaryDocumentResponse createBeneficiaryDocument(BeneficiaryDocumentRequest request);

    BeneficiaryDocumentResponse updateBeneficiaryDocument(Long id, BeneficiaryDocumentRequest request);

    BeneficiaryDocumentResponse getBeneficiaryDocumentById(Long id);

    List<BeneficiaryDocumentResponse> getAllBeneficiaryDocuments();

    java.util.List<BeneficiaryDocumentResponse> getBeneficiaryDocumentsByBeneficiaryId(Long beneficiaryId);

    void deleteBeneficiaryDocument(Long id);
}
