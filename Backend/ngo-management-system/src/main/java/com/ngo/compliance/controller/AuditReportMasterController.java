package com.ngo.compliance.controller;

import com.ngo.compliance.common.ApiResponse;
import com.ngo.compliance.dto.AuditReportMasterDto;
import com.ngo.compliance.service.AuditReportMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/audit-reports")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")public class AuditReportMasterController {

    private final AuditReportMasterService service;

    @PostMapping
    public ApiResponse<AuditReportMasterDto> create(@Valid @RequestBody AuditReportMasterDto dto) {
        return ApiResponse.success("Audit report created", service.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<AuditReportMasterDto> update(@PathVariable Long id, @Valid @RequestBody AuditReportMasterDto dto) {
        return ApiResponse.success("Audit report updated", service.update(id, dto));
    }

    @GetMapping("/{id}")
    public ApiResponse<AuditReportMasterDto> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @GetMapping
    public ApiResponse<List<AuditReportMasterDto>> getAll() {
        return ApiResponse.success(service.getAll());
    }

    @GetMapping("/compliance/{complianceId}")
    public ApiResponse<List<AuditReportMasterDto>> getByCompliance(@PathVariable Long complianceId) {
        return ApiResponse.success(service.getByCompliance(complianceId));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
