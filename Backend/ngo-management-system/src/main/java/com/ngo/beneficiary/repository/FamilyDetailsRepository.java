package com.ngo.beneficiary.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.beneficiary.entity.FamilyDetails;

@Repository
public interface FamilyDetailsRepository extends JpaRepository<FamilyDetails, Long> {

    java.util.List<FamilyDetails> findByBeneficiaryId(Long beneficiaryId);
}
