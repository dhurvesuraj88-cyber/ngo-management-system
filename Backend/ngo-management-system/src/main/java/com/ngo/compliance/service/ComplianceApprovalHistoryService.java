package com.ngo.compliance.service;

import com.ngo.compliance.dto.ApprovalActionRequest;
import com.ngo.compliance.dto.ComplianceApprovalHistoryDto;

import java.util.List;

public interface ComplianceApprovalHistoryService {
    ComplianceApprovalHistoryDto approve(Long complianceId, ApprovalActionRequest request);
    ComplianceApprovalHistoryDto reject(Long complianceId, ApprovalActionRequest request);
    List<ComplianceApprovalHistoryDto> getHistory(Long complianceId);
}
