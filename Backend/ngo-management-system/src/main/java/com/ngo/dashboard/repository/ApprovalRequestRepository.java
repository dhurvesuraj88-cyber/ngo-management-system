package com.ngo.dashboard.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.ApprovalRequest;
import com.ngo.dashboard.enums.ApprovalStatus;


@Repository
public interface ApprovalRequestRepository 
        extends JpaRepository<ApprovalRequest, Long> {


    List<ApprovalRequest> findByStatus(ApprovalStatus status);


    List<ApprovalRequest> findByModuleName(String moduleName);


    List<ApprovalRequest> findByRequestedBy(Long requestedBy);


    List<ApprovalRequest> findByReferenceId(Long referenceId);

}