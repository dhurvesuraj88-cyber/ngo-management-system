package com.ngo.complaint.serviceimpl;

import java.time.Duration;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ngo.complaint.dto.*;
import com.ngo.complaint.entity.*;
import com.ngo.complaint.enums.*;
import com.ngo.complaint.repository.*;
import com.ngo.complaint.service.ComplaintService;

@Service
@Transactional
public class ComplaintServiceImpl implements ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Autowired
    private ComplaintActionLogRepository actionLogRepository;

    @Autowired
    private SuggestionRepository suggestionRepository;

    @Override
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    @Override
    public Complaint getComplaintById(Long id) {
        return complaintRepository.findById(id).orElse(null);
    }

    @Override
    public Complaint registerComplaint(ComplaintRequestDto dto) {
        String ticketNumber = "CMP-" + LocalDateTime.now().getYear() + "-" + (1000 + (long)(Math.random() * 9000));
        
        boolean isAnon = Boolean.TRUE.equals(dto.getIsAnonymous());

        Complaint complaint = Complaint.builder()
                .ticketNumber(ticketNumber)
                .complainantName(isAnon ? "Anonymous Complainant" : dto.getComplainantName())
                .contactEmail(isAnon ? "N/A" : dto.getContactEmail())
                .contactPhone(isAnon ? "N/A" : dto.getContactPhone())
                .isAnonymous(isAnon)
                .category(dto.getCategory())
                .priority(dto.getPriority() != null ? dto.getPriority() : ComplaintPriority.MEDIUM)
                .department(dto.getDepartment())
                .subject(dto.getSubject())
                .description(dto.getDescription())
                .attachmentUrl(dto.getAttachmentUrl())
                .assignedTo(dto.getAssignedTo() != null ? dto.getAssignedTo() : "Unassigned")
                .status(ComplaintStatus.PENDING)
                .targetResolutionDate(dto.getTargetResolutionDate() != null ? dto.getTargetResolutionDate() : java.time.LocalDate.now().plusDays(7))
                .build();

        Complaint saved = complaintRepository.save(complaint);

        // Initial Action Log
        ComplaintActionLog initialLog = ComplaintActionLog.builder()
                .complaint(saved)
                .performedBy(isAnon ? "Anonymous User" : (dto.getComplainantName() != null ? dto.getComplainantName() : "System"))
                .previousStatus(null)
                .newStatus(ComplaintStatus.PENDING)
                .notes("Complaint registered and assigned ticket number " + ticketNumber)
                .logTimestamp(LocalDateTime.now())
                .build();
        actionLogRepository.save(initialLog);

        return saved;
    }

    @Override
    public Complaint updateResolutionStatus(Long id, ResolutionUpdateRequestDto dto) {
        Complaint complaint = complaintRepository.findById(id).orElse(null);
        if (complaint == null) {
            return null;
        }

        ComplaintStatus oldStatus = complaint.getStatus();
        ComplaintStatus newStatus = dto.getStatus();

        complaint.setStatus(newStatus);
        if (dto.getAssignedTo() != null) {
            complaint.setAssignedTo(dto.getAssignedTo());
        }
        if (dto.getTargetResolutionDate() != null) {
            complaint.setTargetResolutionDate(dto.getTargetResolutionDate());
        }
        if (dto.getResolutionSummary() != null && !dto.getResolutionSummary().isBlank()) {
            complaint.setResolutionSummary(dto.getResolutionSummary());
        }
        if (dto.getSatisfactionRating() != null) {
            complaint.setSatisfactionRating(dto.getSatisfactionRating());
        }
        if (dto.getFeedbackComments() != null) {
            complaint.setFeedbackComments(dto.getFeedbackComments());
        }

        if (newStatus == ComplaintStatus.RESOLVED || newStatus == ComplaintStatus.CLOSED) {
            if (complaint.getResolutionDate() == null) {
                complaint.setResolutionDate(LocalDateTime.now());
            }
        }

        Complaint updated = complaintRepository.save(complaint);

        // Create log entry
        ComplaintActionLog actionLog = ComplaintActionLog.builder()
                .complaint(updated)
                .performedBy(dto.getPerformedBy() != null ? dto.getPerformedBy() : "Staff Handler")
                .previousStatus(oldStatus)
                .newStatus(newStatus)
                .notes(dto.getNotes() != null ? dto.getNotes() : "Updated status from " + oldStatus + " to " + newStatus)
                .logTimestamp(LocalDateTime.now())
                .build();
        actionLogRepository.save(actionLog);

        return updated;
    }

    @Override
    public List<ComplaintActionLog> getComplaintLogs(Long complaintId) {
        return actionLogRepository.findByComplaintIdOrderByLogTimestampAsc(complaintId);
    }

    @Override
    public List<Suggestion> getAllSuggestions() {
        return suggestionRepository.findAllByOrderByUpvotesDesc();
    }

    @Override
    public Suggestion getSuggestionById(Long id) {
        return suggestionRepository.findById(id).orElse(null);
    }

    @Override
    public Suggestion submitSuggestion(SuggestionRequestDto dto) {
        String code = "SUG-" + LocalDateTime.now().getYear() + "-" + (1000 + (long)(Math.random() * 9000));
        boolean isAnon = Boolean.TRUE.equals(dto.getIsAnonymous());

        Suggestion suggestion = Suggestion.builder()
                .suggestionCode(code)
                .title(dto.getTitle())
                .submitterName(isAnon ? "Anonymous Submitter" : dto.getSubmitterName())
                .submitterEmail(isAnon ? "N/A" : dto.getSubmitterEmail())
                .isAnonymous(isAnon)
                .category(dto.getCategory())
                .description(dto.getDescription())
                .impactAssessment(dto.getImpactAssessment())
                .upvotes(0)
                .status(SuggestionStatus.SUBMITTED)
                .build();

        return suggestionRepository.save(suggestion);
    }

    @Override
    public Suggestion updateSuggestionStatus(Long id, SuggestionResponseDto dto) {
        Suggestion suggestion = suggestionRepository.findById(id).orElse(null);
        if (suggestion == null) return null;

        suggestion.setStatus(dto.getStatus());
        if (dto.getCommitteeResponse() != null) {
            suggestion.setCommitteeResponse(dto.getCommitteeResponse());
        }
        return suggestionRepository.save(suggestion);
    }

    @Override
    public Suggestion upvoteSuggestion(Long id) {
        Suggestion suggestion = suggestionRepository.findById(id).orElse(null);
        if (suggestion == null) return null;

        suggestion.setUpvotes(suggestion.getUpvotes() + 1);
        return suggestionRepository.save(suggestion);
    }

    @Override
    public FeedbackAnalyticsDto getAnalytics() {
        List<Complaint> complaints = complaintRepository.findAll();
        List<Suggestion> suggestions = suggestionRepository.findAll();

        long totalComplaints = complaints.size();
        long openComplaints = complaints.stream()
                .filter(c -> c.getStatus() == ComplaintStatus.PENDING || c.getStatus() == ComplaintStatus.IN_PROGRESS)
                .count();
        long resolvedComplaints = complaints.stream()
                .filter(c -> c.getStatus() == ComplaintStatus.RESOLVED || c.getStatus() == ComplaintStatus.CLOSED)
                .count();
        long rejectedComplaints = complaints.stream()
                .filter(c -> c.getStatus() == ComplaintStatus.REJECTED)
                .count();

        double resolutionRate = totalComplaints > 0 ? ((double) resolvedComplaints / totalComplaints) * 100.0 : 0.0;

        // Average Resolution Days
        double avgResolutionDays = complaints.stream()
                .filter(c -> c.getResolutionDate() != null && c.getCreatedDate() != null)
                .mapToLong(c -> Math.max(1, Duration.between(c.getCreatedDate(), c.getResolutionDate()).toDays()))
                .average()
                .orElse(2.5);

        Double avgRating = complaintRepository.getAverageSatisfactionRating();

        long totalSuggestions = suggestions.size();
        long acceptedSuggestions = suggestions.stream().filter(s -> s.getStatus() == SuggestionStatus.ACCEPTED).count();
        long implementedSuggestions = suggestions.stream().filter(s -> s.getStatus() == SuggestionStatus.IMPLEMENTED).count();

        Map<String, Long> byCategory = complaints.stream()
                .collect(Collectors.groupingBy(c -> c.getCategory().name(), Collectors.counting()));
        
        Map<String, Long> byPriority = complaints.stream()
                .collect(Collectors.groupingBy(c -> c.getPriority().name(), Collectors.counting()));

        Map<String, Long> byStatus = complaints.stream()
                .collect(Collectors.groupingBy(c -> c.getStatus().name(), Collectors.counting()));

        Map<String, Long> sugByCategory = suggestions.stream()
                .collect(Collectors.groupingBy(s -> s.getCategory().name(), Collectors.counting()));

        return FeedbackAnalyticsDto.builder()
                .totalComplaints(totalComplaints)
                .openComplaints(openComplaints)
                .resolvedComplaints(resolvedComplaints)
                .rejectedComplaints(rejectedComplaints)
                .resolutionRatePercentage(Math.round(resolutionRate * 10.0) / 10.0)
                .averageResolutionDays(Math.round(avgResolutionDays * 10.0) / 10.0)
                .averageSatisfactionRating(avgRating != null ? Math.round(avgRating * 10.0) / 10.0 : 4.5)
                .totalSuggestions(totalSuggestions)
                .acceptedSuggestions(acceptedSuggestions)
                .implementedSuggestions(implementedSuggestions)
                .complaintsByCategory(byCategory)
                .complaintsByPriority(byPriority)
                .complaintsByStatus(byStatus)
                .suggestionsByCategory(sugByCategory)
                .build();
    }
}
