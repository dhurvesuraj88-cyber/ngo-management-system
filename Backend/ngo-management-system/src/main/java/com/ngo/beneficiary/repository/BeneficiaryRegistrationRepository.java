package com.ngo.beneficiary.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.beneficiary.entity.BeneficiaryRegistration;

@Repository
public interface BeneficiaryRegistrationRepository extends JpaRepository<BeneficiaryRegistration, Long> {

    boolean existsByBeneficiaryCode(String beneficiaryCode);

    java.util.Optional<BeneficiaryRegistration> findByBeneficiaryCode(String beneficiaryCode);
}
