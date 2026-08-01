package com.ngo.compliance.repository;

import com.ngo.compliance.entity.ComplianceTypeMaster;
import com.ngo.compliance.entity.enums.ActiveStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ComplianceTypeMasterRepository extends JpaRepository<ComplianceTypeMaster, Long> {
    Optional<ComplianceTypeMaster> findByComplianceCode(String complianceCode);
    boolean existsByComplianceCode(String complianceCode);
    List<ComplianceTypeMaster> findByStatus(ActiveStatus status);
}
