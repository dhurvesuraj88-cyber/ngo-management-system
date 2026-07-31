package com.ngo.compliance.controller;

import com.ngo.compliance.entity.ComplianceActivityLog;
import com.ngo.compliance.service.ComplianceActivityLogService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliances/{complianceId}/activity-log")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ComplianceActivityLogController {

    private final ComplianceActivityLogService activityService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ComplianceActivityLog saveActivity(
            @PathVariable Long complianceId,
            @RequestBody ComplianceActivityLog activityLog) {

        return activityService.saveActivity(complianceId, activityLog);
    }

    @GetMapping
    public List<ComplianceActivityLog> getActivitiesByComplianceId(
            @PathVariable Long complianceId) {

        return activityService.getActivitiesByComplianceId(complianceId);
    }

    @GetMapping("/{logId}")
    public ComplianceActivityLog getActivityById(
            @PathVariable Long logId) {

        return activityService.getActivityById(logId);
    }

    @PutMapping("/{logId}")
    public ComplianceActivityLog updateActivity(
            @PathVariable Long logId,
            @RequestBody ComplianceActivityLog activityLog) {

        return activityService.updateActivity(logId, activityLog);
    }

    @DeleteMapping("/{logId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteActivity(
            @PathVariable Long logId) {

        activityService.deleteActivity(logId);
    }
}