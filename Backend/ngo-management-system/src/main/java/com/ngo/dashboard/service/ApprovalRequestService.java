package com.ngo.dashboard.service;

import java.util.List;

import com.ngo.dashboard.entity.ApprovalRequest;


public interface ApprovalRequestService {


    ApprovalRequest createRequest(
            ApprovalRequest request
    );


    List<ApprovalRequest> getAllRequests();


    ApprovalRequest getRequestById(Long id);


    ApprovalRequest updateRequest(
            Long id,
            ApprovalRequest request
    );


    void deleteRequest(Long id);


    List<ApprovalRequest> getPendingRequests();


    List<ApprovalRequest> getRequestsByModule(
            String moduleName
    );


    ApprovalRequest approveRequest(
            Long id,
            Long approvedBy,
            String remarks
    );


    ApprovalRequest rejectRequest(
            Long id,
            Long approvedBy,
            String remarks
    );

}