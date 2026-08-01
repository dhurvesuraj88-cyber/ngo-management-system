package com.ngo.compliance.controller;

import com.ngo.compliance.common.ApiResponse;
import com.ngo.compliance.dto.ComplianceMasterDto;
import com.ngo.compliance.entity.enums.ComplianceStatus;
import com.ngo.compliance.service.ComplianceMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliances")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ComplianceMasterController {

    private final ComplianceMasterService service;

    @PostMapping
    public ApiResponse<ComplianceMasterDto> create(@Valid @RequestBody ComplianceMasterDto dto) {
        return ApiResponse.success("Compliance record created", service.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<ComplianceMasterDto> update(@PathVariable Long id, @Valid @RequestBody ComplianceMasterDto dto) {
        return ApiResponse.success("Compliance record updated", service.update(id, dto));
    }

    @GetMapping("/{id}")
    public ApiResponse<ComplianceMasterDto> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @GetMapping
    public ApiResponse<List<ComplianceMasterDto>> getAll(
            @RequestParam(required = false) ComplianceStatus status,
            @RequestParam(required = false) Long complianceTypeId) {
        if (status != null) {
            return ApiResponse.success(service.getByStatus(status));
        }
        if (complianceTypeId != null) {
            return ApiResponse.success(service.getByType(complianceTypeId));
        }
        return ApiResponse.success(service.getAll());
    }

    @GetMapping("/expiring")
    public ApiResponse<List<ComplianceMasterDto>> getExpiring(@RequestParam(defaultValue = "60") int days) {
        return ApiResponse.success(service.getExpiringInDays(days));
    }

    @PostMapping("/refresh-expired")
    public ApiResponse<String> refreshExpired() {
        int count = service.refreshExpiredStatuses();
        return ApiResponse.success(count + " record(s) marked as EXPIRED", null);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
