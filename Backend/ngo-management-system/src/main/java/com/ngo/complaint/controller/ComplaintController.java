package com.ngo.complaint.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ngo.complaint.dto.*;
import com.ngo.complaint.entity.*;
import com.ngo.complaint.service.ComplaintService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    // --- Complaints Endpoints ---
    @GetMapping
    public ResponseEntity<List<Complaint>> getAllComplaints() {
        return ResponseEntity.ok(complaintService.getAllComplaints());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Complaint> getComplaintById(@PathVariable Long id) {
        Complaint complaint = complaintService.getComplaintById(id);
        if (complaint == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(complaint);
    }

    @PostMapping
    public ResponseEntity<Complaint> registerComplaint(@Valid @RequestBody ComplaintRequestDto dto) {
        return new ResponseEntity<>(complaintService.registerComplaint(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}/resolution")
    public ResponseEntity<Complaint> updateResolutionStatus(
            @PathVariable Long id,
            @Valid @RequestBody ResolutionUpdateRequestDto dto) {
        Complaint updated = complaintService.updateResolutionStatus(id, dto);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}/logs")
    public ResponseEntity<List<ComplaintActionLog>> getComplaintLogs(@PathVariable Long id) {
        return ResponseEntity.ok(complaintService.getComplaintLogs(id));
    }

    // --- Suggestions Endpoints ---
    @GetMapping("/suggestions")
    public ResponseEntity<List<Suggestion>> getAllSuggestions() {
        return ResponseEntity.ok(complaintService.getAllSuggestions());
    }

    @GetMapping("/suggestions/{id}")
    public ResponseEntity<Suggestion> getSuggestionById(@PathVariable Long id) {
        Suggestion suggestion = complaintService.getSuggestionById(id);
        if (suggestion == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(suggestion);
    }

    @PostMapping("/suggestions")
    public ResponseEntity<Suggestion> submitSuggestion(@Valid @RequestBody SuggestionRequestDto dto) {
        return new ResponseEntity<>(complaintService.submitSuggestion(dto), HttpStatus.CREATED);
    }

    @PutMapping("/suggestions/{id}/status")
    public ResponseEntity<Suggestion> updateSuggestionStatus(
            @PathVariable Long id,
            @Valid @RequestBody SuggestionResponseDto dto) {
        Suggestion updated = complaintService.updateSuggestionStatus(id, dto);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/suggestions/{id}/upvote")
    public ResponseEntity<Suggestion> upvoteSuggestion(@PathVariable Long id) {
        Suggestion updated = complaintService.upvoteSuggestion(id);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // --- Analytics Endpoint ---
    @GetMapping("/analytics")
    public ResponseEntity<FeedbackAnalyticsDto> getAnalytics() {
        return ResponseEntity.ok(complaintService.getAnalytics());
    }
}
