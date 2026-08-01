package com.ngo.compliance.repository;

import com.ngo.compliance.entity.ComplianceReminderMaster;
import com.ngo.compliance.entity.enums.ReminderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ComplianceReminderMasterRepository extends JpaRepository<ComplianceReminderMaster, Long> {
    List<ComplianceReminderMaster> findByCompliance_ComplianceId(Long complianceId);
    List<ComplianceReminderMaster> findByReminderDateLessThanEqualAndReminderStatus(LocalDate date, ReminderStatus status);
}
