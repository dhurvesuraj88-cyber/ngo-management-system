package com.ngo.beneficiary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.beneficiary.entity.FinancialStatus;

@Repository
public interface FinancialStatusRepository extends JpaRepository<FinancialStatus, Long> {

    java.util.List<FinancialStatus> findByBeneficiaryId(Long beneficiaryId);
}
