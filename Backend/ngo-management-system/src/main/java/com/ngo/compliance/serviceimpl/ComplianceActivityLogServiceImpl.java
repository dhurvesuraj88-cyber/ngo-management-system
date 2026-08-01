package com.ngo.compliance.serviceimpl;

import com.ngo.compliance.entity.ComplianceActivityLog;
import com.ngo.compliance.entity.ComplianceMaster;
import com.ngo.compliance.repository.ComplianceActivityLogRepository;
import com.ngo.compliance.repository.ComplianceMasterRepository;
import com.ngo.compliance.service.ComplianceActivityLogService;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ComplianceActivityLogServiceImpl implements ComplianceActivityLogService {

    private final ComplianceActivityLogRepository activityRepository;
    private final ComplianceMasterRepository complianceRepository;

    @Override
    public ComplianceActivityLog saveActivity(Long complianceId, ComplianceActivityLog activityLog) {

        ComplianceMaster compliance = complianceRepository.findById(complianceId)
                .orElseThrow(() -> new ResourceNotFoundException("Compliance not found with id : " + complianceId));

        activityLog.setCompliance(compliance);

        return activityRepository.save(activityLog);
    }

    @Override
    public List<ComplianceActivityLog> getAllActivities() {
        return activityRepository.findAll();
    }

    @Override
    public List<ComplianceActivityLog> getActivitiesByComplianceId(Long complianceId) {
        return activityRepository.findByComplianceComplianceId(complianceId);
    }

    @Override
    public ComplianceActivityLog getActivityById(Long logId) {
        return activityRepository.findById(logId)
                .orElseThrow(() -> new ResourceNotFoundException("Activity Log not found with id : " + logId));
    }

    @Override
    public ComplianceActivityLog updateActivity(Long logId, ComplianceActivityLog activityLog) {

        ComplianceActivityLog existing = getActivityById(logId);

        existing.setActionType(activityLog.getActionType());
        existing.setPerformedBy(activityLog.getPerformedBy());
        existing.setDescription(activityLog.getDescription());

        return activityRepository.save(existing);
    }

    @Override
    public void deleteActivity(Long logId) {

        ComplianceActivityLog activity = getActivityById(logId);

        activityRepository.delete(activity);
    }
}