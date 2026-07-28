package com.ngo.event.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Aggregate, organization-wide snapshot of event activity, powering the
 * Event Management dashboard.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventDashboardResponse {

    private long totalEvents;

    private long upcomingEvents;

    private long completedEvents;

    private long cancelledEvents;

    private long totalInvitations;

    private long acceptedInvitations;

    private long totalRegistrations;

    private double attendancePercentage;

    private BigDecimal totalExpenses;

    private Map<String, BigDecimal> expenseByCategory;

    private List<EventWiseSummaryResponse> eventWiseSummary;
}
