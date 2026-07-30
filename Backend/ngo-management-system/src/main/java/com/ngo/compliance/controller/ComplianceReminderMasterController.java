package com.ngo.compliance.controller;

import com.ngo.compliance.common.ApiResponse;
import com.ngo.compliance.dto.ComplianceReminderMasterDto;
import com.ngo.compliance.service.ComplianceReminderMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliance-reminders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ComplianceReminderMasterController {

    private final ComplianceReminderMasterService service;

    @PostMapping
    public ApiResponse<ComplianceReminderMasterDto> create(@Valid @RequestBody ComplianceReminderMasterDto dto) {
        return ApiResponse.success("Reminder scheduled", service.create(dto));
    }

    @GetMapping
    public ApiResponse<List<ComplianceReminderMasterDto>> getAll() {
        return ApiResponse.success(service.getAll());
    }

    @GetMapping("/compliance/{complianceId}")
    public ApiResponse<List<ComplianceReminderMasterDto>> getByCompliance(@PathVariable Long complianceId) {
        return ApiResponse.success(service.getByCompliance(complianceId));
    }

    @PostMapping("/process-due")
    public ApiResponse<String> processDue() {
        int count = service.processDueReminders();
        return ApiResponse.success(count + " reminder(s) processed and marked SENT", null);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
