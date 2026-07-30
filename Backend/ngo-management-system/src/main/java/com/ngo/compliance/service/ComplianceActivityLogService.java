package com.ngo.compliance.service;

import com.ngo.compliance.entity.ComplianceActivityLog;

import java.util.List;

public interface ComplianceActivityLogService {

    ComplianceActivityLog saveActivity(Long complianceId, ComplianceActivityLog activityLog);

    List<ComplianceActivityLog> getAllActivities();

    List<ComplianceActivityLog> getActivitiesByComplianceId(Long complianceId);

    ComplianceActivityLog getActivityById(Long logId);

    ComplianceActivityLog updateActivity(Long logId, ComplianceActivityLog activityLog);

    void deleteActivity(Long logId);
}