package com.ngo.compliance.repository;

import com.ngo.compliance.entity.AuditReportMaster;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditReportMasterRepository extends JpaRepository<AuditReportMaster, Long> {
    List<AuditReportMaster> findByCompliance_ComplianceId(Long complianceId);
    List<AuditReportMaster> findByFinancialYear(String financialYear);
}
