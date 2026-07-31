package com.ngo.compliance.service;

import com.ngo.compliance.dto.ComplianceReminderMasterDto;

import java.util.List;

public interface ComplianceReminderMasterService {
    ComplianceReminderMasterDto create(ComplianceReminderMasterDto dto);
    List<ComplianceReminderMasterDto> getByCompliance(Long complianceId);
    List<ComplianceReminderMasterDto> getAll();
    /** Marks reminders whose reminder_date has arrived as SENT and dispatches notifications. */
    int processDueReminders();
    void delete(Long id);
}
