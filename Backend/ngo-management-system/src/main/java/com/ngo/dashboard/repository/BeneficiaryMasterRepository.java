package com.ngo.dashboard.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.BeneficiaryMaster;

@Repository
public interface BeneficiaryMasterRepository extends JpaRepository<BeneficiaryMaster, Long> {

    Optional<BeneficiaryMaster> findByBeneficiaryCode(String beneficiaryCode);

    boolean existsByBeneficiaryCode(String beneficiaryCode);
}