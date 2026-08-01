package com.ngo.dashboard.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.ngo.dashboard.entity.ApprovalRequest;
import com.ngo.dashboard.service.ApprovalRequestService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/dash/approvals")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ApprovalRequestController {


    private final ApprovalRequestService approvalService;




    @PostMapping
    public ResponseEntity<ApprovalRequest> createRequest(
            @RequestBody ApprovalRequest request) {


        return new ResponseEntity<>(
                approvalService.createRequest(request),
                HttpStatus.CREATED
        );
    }





    @GetMapping
    public ResponseEntity<List<ApprovalRequest>> getAll(){

        return ResponseEntity.ok(
                approvalService.getAllRequests()
        );
    }





    @GetMapping("/{id}")
    public ResponseEntity<ApprovalRequest> getById(
            @PathVariable Long id){


        return ResponseEntity.ok(
                approvalService.getRequestById(id)
        );
    }





    @PutMapping("/{id}")
    public ResponseEntity<ApprovalRequest> update(
            @PathVariable Long id,
            @RequestBody ApprovalRequest request){


        return ResponseEntity.ok(
                approvalService.updateRequest(id, request)
        );
    }





    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @PathVariable Long id){


        approvalService.deleteRequest(id);


        return ResponseEntity.ok(
                "Approval request deleted successfully"
        );
    }





    @GetMapping("/pending")
    public ResponseEntity<List<ApprovalRequest>> pending(){


        return ResponseEntity.ok(
                approvalService.getPendingRequests()
        );
    }





    @GetMapping("/module/{moduleName}")
    public ResponseEntity<List<ApprovalRequest>> byModule(
            @PathVariable String moduleName){


        return ResponseEntity.ok(
                approvalService.getRequestsByModule(moduleName)
        );
    }





    @PutMapping("/{id}/approve")
    public ResponseEntity<ApprovalRequest> approve(
            @PathVariable Long id,
            @RequestParam Long approvedBy,
            @RequestParam(required = false) String remarks){


        return ResponseEntity.ok(
                approvalService.approveRequest(
                        id,
                        approvedBy,
                        remarks
                )
        );
    }





    @PutMapping("/{id}/reject")
    public ResponseEntity<ApprovalRequest> reject(
            @PathVariable Long id,
            @RequestParam Long approvedBy,
            @RequestParam(required = false) String remarks){


        return ResponseEntity.ok(
                approvalService.rejectRequest(
                        id,
                        approvedBy,
                        remarks
                )
        );
    }

}