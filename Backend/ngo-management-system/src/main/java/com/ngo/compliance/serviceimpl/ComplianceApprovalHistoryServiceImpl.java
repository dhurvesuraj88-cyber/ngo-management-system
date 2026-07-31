package com.ngo.compliance.serviceimpl;

import com.ngo.compliance.dto.ApprovalActionRequest;
import com.ngo.compliance.dto.ComplianceApprovalHistoryDto;
import com.ngo.compliance.entity.ComplianceActivityLog;
import com.ngo.compliance.entity.ComplianceApprovalHistory;
import com.ngo.compliance.entity.ComplianceMaster;
import com.ngo.compliance.entity.enums.ApprovalStatus;
import com.ngo.compliance.entity.enums.ComplianceStatus;

import com.ngo.compliance.repository.ComplianceActivityLogRepository;
import com.ngo.compliance.repository.ComplianceApprovalHistoryRepository;
import com.ngo.compliance.repository.ComplianceMasterRepository;
import com.ngo.compliance.service.ComplianceApprovalHistoryService;
import com.ngo.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ComplianceApprovalHistoryServiceImpl implements ComplianceApprovalHistoryService {

    private final ComplianceApprovalHistoryRepository repository;
    private final ComplianceMasterRepository complianceMasterRepository;
    private final ComplianceActivityLogRepository activityLogRepository;

    @Override
    public ComplianceApprovalHistoryDto approve(Long complianceId, ApprovalActionRequest request) {
        return recordDecision(complianceId, request, ApprovalStatus.APPROVED);
    }

    @Override
    public ComplianceApprovalHistoryDto reject(Long complianceId, ApprovalActionRequest request) {
        return recordDecision(complianceId, request, ApprovalStatus.REJECTED);
    }

    private ComplianceApprovalHistoryDto recordDecision(Long complianceId, ApprovalActionRequest request, ApprovalStatus decision) {
        ComplianceMaster compliance = complianceMasterRepository.findById(complianceId)
                .orElseThrow(() -> ResourceNotFoundException.of("Compliance", complianceId));

        ComplianceApprovalHistory history = ComplianceApprovalHistory.builder()
                .compliance(compliance)
                .action(decision == ApprovalStatus.APPROVED ? "APPROVE" : "REJECT")
                .approvedBy(request.getApprovedBy())
                .approvalStatus(decision)
                .comments(request.getComments())
                .build();
        ComplianceApprovalHistory saved = repository.save(history);

        // Sync compliance_master
        compliance.setApprovedBy(request.getApprovedBy());
        compliance.setApprovalDate(LocalDate.now());
        if (decision == ApprovalStatus.APPROVED) {
            compliance.setComplianceStatus(ComplianceStatus.ACTIVE);
        }
        complianceMasterRepository.save(compliance);

        activityLogRepository.save(ComplianceActivityLog.builder()
                .compliance(compliance)
                .actionType(decision == ApprovalStatus.APPROVED ? "APPROVED" : "REJECTED")
                .performedBy(request.getApprovedBy())
                .description(request.getComments())
                .build());

        return toDto(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ComplianceApprovalHistoryDto> getHistory(Long complianceId) {
        return repository.findByCompliance_ComplianceIdOrderByApprovalDateDesc(complianceId)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    private ComplianceApprovalHistoryDto toDto(ComplianceApprovalHistory e) {
        return ComplianceApprovalHistoryDto.builder()
                .approvalId(e.getApprovalId())
                .complianceId(e.getCompliance().getComplianceId())
                .action(e.getAction())
                .approvedBy(e.getApprovedBy())
                .approvalStatus(e.getApprovalStatus())
                .comments(e.getComments())
                .approvalDate(e.getApprovalDate())
                .build();
    }
}
