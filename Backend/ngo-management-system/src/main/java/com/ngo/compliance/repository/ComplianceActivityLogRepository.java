package com.ngo.compliance.repository;

import com.ngo.compliance.entity.ComplianceActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplianceActivityLogRepository extends JpaRepository<ComplianceActivityLog, Long> {

    List<ComplianceActivityLog> findByComplianceComplianceId(Long complianceId);

}