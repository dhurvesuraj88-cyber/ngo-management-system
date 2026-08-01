package com.ngo.beneficiary.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.beneficiary.entity.BeneficiaryDocument;

@Repository
public interface BeneficiaryDocumentRepository extends JpaRepository<BeneficiaryDocument, Long> {

    java.util.List<BeneficiaryDocument> findByBeneficiaryId(Long beneficiaryId);
}
