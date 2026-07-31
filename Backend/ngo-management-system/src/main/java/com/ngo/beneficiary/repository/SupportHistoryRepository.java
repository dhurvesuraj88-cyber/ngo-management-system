package com.ngo.beneficiary.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.beneficiary.entity.SupportHistory;

@Repository
public interface SupportHistoryRepository extends JpaRepository<SupportHistory, Long> {

    java.util.List<SupportHistory> findByBeneficiaryId(Long beneficiaryId);
}
