package com.ngo.compliance.controller;

import com.ngo.compliance.common.ApiResponse;
import com.ngo.compliance.dto.ApprovalActionRequest;
import com.ngo.compliance.dto.ComplianceApprovalHistoryDto;
import com.ngo.compliance.service.ComplianceApprovalHistoryService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliances/{complianceId}/approvals")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")public class ComplianceApprovalController {

    private final ComplianceApprovalHistoryService service;

    @PostMapping("/approve")
    public ApiResponse<ComplianceApprovalHistoryDto> approve(@PathVariable Long complianceId,
                                                               @Valid @RequestBody ApprovalActionRequest request) {
        return ApiResponse.success("Compliance approved", service.approve(complianceId, request));
    }

    @PostMapping("/reject")
    public ApiResponse<ComplianceApprovalHistoryDto> reject(@PathVariable Long complianceId,
                                                              @Valid @RequestBody ApprovalActionRequest request) {
        return ApiResponse.success("Compliance rejected", service.reject(complianceId, request));
    }

    @GetMapping
    public ApiResponse<List<ComplianceApprovalHistoryDto>> getHistory(@PathVariable Long complianceId) {
        return ApiResponse.success(service.getHistory(complianceId));
    }
}
