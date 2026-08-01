package com.ngo.complaint.dto;

import java.util.Map;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackAnalyticsDto {

    private long totalComplaints;
    private long openComplaints;
    private long resolvedComplaints;
    private long rejectedComplaints;
    private double resolutionRatePercentage;
    private double averageResolutionDays;
    private double averageSatisfactionRating;

    private long totalSuggestions;
    private long acceptedSuggestions;
    private long implementedSuggestions;

    private Map<String, Long> complaintsByCategory;
    private Map<String, Long> complaintsByPriority;
    private Map<String, Long> complaintsByStatus;
    private Map<String, Long> suggestionsByCategory;
}
