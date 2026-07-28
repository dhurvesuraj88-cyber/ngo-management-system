package com.ngo.event.dto.response;

import com.ngo.event.entity.enums.EventStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Per-event rollup of invitations, registrations, attendance, and
 * expenses, used as a row in the dashboard's event-wise summary.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventWiseSummaryResponse {

    private Long eventId;

    private String eventCode;

    private String eventName;

    private EventStatus eventStatus;

    private LocalDate startDate;

    private LocalDate endDate;

    private long totalInvitations;

    private long acceptedInvitations;

    private long totalRegistrations;

    private long totalAttendance;

    private double attendancePercentage;

    private long totalFeedback;

    private double averageOverallRating;

    private BigDecimal totalExpenses;
}
