package com.ngo.dashboard.serviceIMPL;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.ApprovalRequest;
import com.ngo.dashboard.enums.ApprovalStatus;
import com.ngo.dashboard.repository.ApprovalRequestRepository;
import com.ngo.dashboard.service.ApprovalRequestService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class ApprovalRequestServiceImpl 
        implements ApprovalRequestService {


    private final ApprovalRequestRepository approvalRepository;



    @Override
    public ApprovalRequest createRequest(
            ApprovalRequest request) {


        return approvalRepository.save(request);
    }





    @Override
    public List<ApprovalRequest> getAllRequests() {

        return approvalRepository.findAll();
    }





    @Override
    public ApprovalRequest getRequestById(Long id) {


        return approvalRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                       "Approval request not found : " + id
                    )
                );
    }





    @Override
    public ApprovalRequest updateRequest(
            Long id,
            ApprovalRequest request) {


        ApprovalRequest existing = getRequestById(id);


        existing.setModuleName(
                request.getModuleName()
        );

        existing.setReferenceId(
                request.getReferenceId()
        );

        existing.setRequestedBy(
                request.getRequestedBy()
        );

        existing.setRemarks(
                request.getRemarks()
        );

        existing.setStatus(
                request.getStatus()
        );


        return approvalRepository.save(existing);
    }





    @Override
    public void deleteRequest(Long id) {

        ApprovalRequest request = getRequestById(id);

        approvalRepository.delete(request);
    }





    @Override
    public List<ApprovalRequest> getPendingRequests() {


        return approvalRepository.findByStatus(
                ApprovalStatus.PENDING
        );
    }





    @Override
    public List<ApprovalRequest> getRequestsByModule(
            String moduleName) {


        return approvalRepository.findByModuleName(moduleName);
    }





    @Override
    public ApprovalRequest approveRequest(
            Long id,
            Long approvedBy,
            String remarks) {


        ApprovalRequest request = getRequestById(id);


        request.setApprovedBy(approvedBy);
        request.setApprovalDate(
                LocalDateTime.now()
        );

        request.setStatus(
                ApprovalStatus.APPROVED
        );

        request.setRemarks(remarks);


        return approvalRepository.save(request);
    }





    @Override
    public ApprovalRequest rejectRequest(
            Long id,
            Long approvedBy,
            String remarks) {


        ApprovalRequest request = getRequestById(id);


        request.setApprovedBy(approvedBy);

        request.setApprovalDate(
                LocalDateTime.now()
        );

        request.setStatus(
                ApprovalStatus.REJECTED
        );

        request.setRemarks(remarks);


        return approvalRepository.save(request);
    }

}