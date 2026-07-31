package com.ngo.compliance.config;

import com.ngo.compliance.service.ComplianceMasterService;
import com.ngo.compliance.service.ComplianceReminderMasterService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Daily background jobs for the Compliance Management module:
 *  1. Flip compliance records to EXPIRED once their expiry_date has passed.
 *  2. Dispatch reminders whose reminder_date has arrived.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ScheduledJobsConfig {

    private final ComplianceMasterService complianceMasterService;
    private final ComplianceReminderMasterService reminderMasterService;

    @Scheduled(cron = "${compliance.reminder.cron:0 0 7 * * *}")
    public void runDailyComplianceJobs() {
        int expired = complianceMasterService.refreshExpiredStatuses();
        int remindersSent = reminderMasterService.processDueReminders();
        log.info("Compliance daily job complete - expired: {}, reminders processed: {}", expired, remindersSent);
    }
}
