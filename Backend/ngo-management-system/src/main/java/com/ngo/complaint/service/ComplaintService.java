package com.ngo.complaint.service;

import java.util.List;

import com.ngo.complaint.dto.*;
import com.ngo.complaint.entity.*;

public interface ComplaintService {

    // --- Complaint Operations ---
    List<Complaint> getAllComplaints();

    Complaint getComplaintById(Long id);

    Complaint registerComplaint(ComplaintRequestDto dto);

    Complaint updateResolutionStatus(Long id, ResolutionUpdateRequestDto dto);

    List<ComplaintActionLog> getComplaintLogs(Long complaintId);

    // --- Suggestion Operations ---
    List<Suggestion> getAllSuggestions();

    Suggestion getSuggestionById(Long id);

    Suggestion submitSuggestion(SuggestionRequestDto dto);

    Suggestion updateSuggestionStatus(Long id, SuggestionResponseDto dto);

    Suggestion upvoteSuggestion(Long id);

    // --- Analytics ---
    FeedbackAnalyticsDto getAnalytics();
}
