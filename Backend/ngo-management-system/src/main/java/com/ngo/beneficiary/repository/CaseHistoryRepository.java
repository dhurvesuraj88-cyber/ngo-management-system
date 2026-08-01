package com.ngo.beneficiary.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.beneficiary.entity.CaseHistory;

@Repository
public interface CaseHistoryRepository extends JpaRepository<CaseHistory, Long> {

    java.util.List<CaseHistory> findByBeneficiaryId(Long beneficiaryId);
}
