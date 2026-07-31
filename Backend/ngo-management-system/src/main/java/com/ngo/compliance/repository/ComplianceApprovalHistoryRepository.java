package com.ngo.compliance.repository;

import com.ngo.compliance.entity.ComplianceApprovalHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplianceApprovalHistoryRepository extends JpaRepository<ComplianceApprovalHistory, Long> {
    List<ComplianceApprovalHistory> findByCompliance_ComplianceIdOrderByApprovalDateDesc(Long complianceId);
}
