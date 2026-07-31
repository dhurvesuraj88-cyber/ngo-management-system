package com.ngo.compliance.controller;

import com.ngo.compliance.common.ApiResponse;
import com.ngo.compliance.dto.ComplianceDocumentVersionDto;
import com.ngo.compliance.service.ComplianceDocumentVersionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliance-versions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ComplianceDocumentVersionController {

    private final ComplianceDocumentVersionService service;

    @PostMapping
    public ApiResponse<ComplianceDocumentVersionDto> uploadVersion(@Valid @RequestBody ComplianceDocumentVersionDto dto) {
        return ApiResponse.success("New version uploaded", service.uploadNewVersion(dto));
    }

    @GetMapping("/{id}")
    public ApiResponse<ComplianceDocumentVersionDto> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @GetMapping("/compliance/{complianceId}")
    public ApiResponse<List<ComplianceDocumentVersionDto>> getHistory(@PathVariable Long complianceId) {
        return ApiResponse.success(service.getHistory(complianceId));
    }
}
