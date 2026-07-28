package com.ngo.event.service.impl;

import com.ngo.event.dto.response.EventDashboardResponse;
import com.ngo.event.dto.response.EventWiseSummaryResponse;
import com.ngo.event.entity.Event;
import com.ngo.event.entity.enums.AttendanceStatus;
import com.ngo.event.entity.enums.EventStatus;
import com.ngo.event.entity.enums.InvitationStatus;
import com.ngo.event.exception.ResourceNotFoundException;
import com.ngo.event.repository.EventAttendanceRepository;
import com.ngo.event.repository.EventExpenseRepository;
import com.ngo.event.repository.EventFeedbackRepository;
import com.ngo.event.repository.EventInvitationRepository;
import com.ngo.event.repository.EventRegistrationRepository;
import com.ngo.event.repository.EventRepository;
import com.ngo.event.service.EventDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Computes the aggregate, organization-wide dashboard snapshot and
 * per-event summaries by combining counts and sums from each of the
 * module's repositories. Kept as a dedicated service (rather than
 * folded into {@code EventServiceImpl}) since it reads across every
 * sub-resource rather than owning one of them.
 */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class EventDashboardServiceImpl implements EventDashboardService {

    private final EventRepository eventRepository;
    private final EventInvitationRepository invitationRepository;
    private final EventRegistrationRepository registrationRepository;
    private final EventAttendanceRepository attendanceRepository;
    private final EventFeedbackRepository feedbackRepository;
    private final EventExpenseRepository expenseRepository;

    @Override
    public EventDashboardResponse getDashboard() {

        long totalEvents = eventRepository.countByDeletedFalse();
        long upcomingEvents = eventRepository.countUpcoming(
                LocalDate.now(), List.of(EventStatus.COMPLETED, EventStatus.CANCELLED));
        long completedEvents = eventRepository.countByDeletedFalseAndEventStatus(EventStatus.COMPLETED);
        long cancelledEvents = eventRepository.countByDeletedFalseAndEventStatus(EventStatus.CANCELLED);

        long totalInvitations = invitationRepository.countByDeletedFalse();
        long acceptedInvitations = invitationRepository.countByInvitationStatusAndDeletedFalse(InvitationStatus.ACCEPTED);

        long totalRegistrations = registrationRepository.countByDeletedFalse();

        long totalAttendanceRecords = attendanceRepository.countByDeletedFalse();
        long presentCount = attendanceRepository.countByAttendanceStatusAndDeletedFalse(AttendanceStatus.PRESENT)
                + attendanceRepository.countByAttendanceStatusAndDeletedFalse(AttendanceStatus.LATE);
        double attendancePercentage = totalAttendanceRecords > 0
                ? (presentCount * 100.0) / totalAttendanceRecords
                : 0.0;

        BigDecimal totalExpenses = expenseRepository.sumAmount();

        Map<String, BigDecimal> expenseByCategory = expenseRepository.sumAmountGroupedByCategory()
                .stream()
                .collect(Collectors.toMap(
                        row -> String.valueOf(row[0]),
                        row -> (BigDecimal) row[1],
                        (a, b) -> a,
                        LinkedHashMap::new));

        List<EventWiseSummaryResponse> eventWiseSummary = eventRepository.findByDeletedFalse()
                .stream()
                .map(this::buildSummary)
                .collect(Collectors.toList());

        return EventDashboardResponse.builder()
                .totalEvents(totalEvents)
                .upcomingEvents(upcomingEvents)
                .completedEvents(completedEvents)
                .cancelledEvents(cancelledEvents)
                .totalInvitations(totalInvitations)
                .acceptedInvitations(acceptedInvitations)
                .totalRegistrations(totalRegistrations)
                .attendancePercentage(attendancePercentage)
                .totalExpenses(totalExpenses)
                .expenseByCategory(expenseByCategory)
                .eventWiseSummary(eventWiseSummary)
                .build();
    }

    @Override
    public EventWiseSummaryResponse getEventSummary(Long eventId) {

        Event event = eventRepository.findByIdAndDeletedFalse(eventId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Event", eventId));

        return buildSummary(event);
    }

    private EventWiseSummaryResponse buildSummary(Event event) {

        Long eventId = event.getId();

        long totalInvitations = invitationRepository.countByEventIdAndDeletedFalse(eventId);
        long acceptedInvitations = invitationRepository.countByEventIdAndInvitationStatusAndDeletedFalse(
                eventId, InvitationStatus.ACCEPTED);

        long totalRegistrations = registrationRepository.countByEventIdAndDeletedFalse(eventId);

        long totalAttendance = attendanceRepository.countByRegistration_Event_IdAndDeletedFalse(eventId);
        long presentAtEvent = attendanceRepository.countByRegistration_Event_IdAndAttendanceStatusAndDeletedFalse(
                eventId, AttendanceStatus.PRESENT)
                + attendanceRepository.countByRegistration_Event_IdAndAttendanceStatusAndDeletedFalse(
                eventId, AttendanceStatus.LATE);
        double attendancePercentage = totalAttendance > 0
                ? (presentAtEvent * 100.0) / totalAttendance
                : 0.0;

        long totalFeedback = feedbackRepository.countByEventIdAndDeletedFalse(eventId);
        Double averageRating = feedbackRepository.averageOverallRatingByEventId(eventId);

        BigDecimal totalExpenses = expenseRepository.sumAmountByEventId(eventId);

        return EventWiseSummaryResponse.builder()
                .eventId(eventId)
                .eventCode(event.getEventCode())
                .eventName(event.getEventName())
                .eventStatus(event.getEventStatus())
                .startDate(event.getStartDate())
                .endDate(event.getEndDate())
                .totalInvitations(totalInvitations)
                .acceptedInvitations(acceptedInvitations)
                .totalRegistrations(totalRegistrations)
                .totalAttendance(totalAttendance)
                .attendancePercentage(attendancePercentage)
                .totalFeedback(totalFeedback)
                .averageOverallRating(averageRating != null ? averageRating : 0.0)
                .totalExpenses(totalExpenses)
                .build();
    }
}
