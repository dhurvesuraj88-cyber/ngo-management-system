package com.ngo.compliance.repository;

import com.ngo.compliance.entity.ComplianceMaster;
import com.ngo.compliance.entity.enums.ComplianceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ComplianceMasterRepository extends JpaRepository<ComplianceMaster, Long> {

    List<ComplianceMaster> findByComplianceType_ComplianceTypeId(Long complianceTypeId);

    List<ComplianceMaster> findByComplianceStatus(ComplianceStatus status);

    @Query("SELECT c FROM ComplianceMaster c WHERE c.expiryDate IS NOT NULL " +
           "AND c.expiryDate BETWEEN :today AND :untilDate")
    List<ComplianceMaster> findExpiringBetween(@Param("today") LocalDate today,
                                                @Param("untilDate") LocalDate untilDate);

    @Query("SELECT c FROM ComplianceMaster c WHERE c.expiryDate IS NOT NULL AND c.expiryDate < :today " +
           "AND c.complianceStatus <> com.ngo.compliance.entity.enums.ComplianceStatus.EXPIRED")
    List<ComplianceMaster> findNewlyExpired(@Param("today") LocalDate today);
}
