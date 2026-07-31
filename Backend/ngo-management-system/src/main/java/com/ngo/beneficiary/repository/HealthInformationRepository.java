package com.ngo.beneficiary.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.beneficiary.entity.HealthInformation;

@Repository
public interface HealthInformationRepository extends JpaRepository<HealthInformation, Long> {

    java.util.List<HealthInformation> findByBeneficiaryId(Long beneficiaryId);
}
