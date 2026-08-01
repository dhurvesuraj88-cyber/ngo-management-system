package com.ngo.event.service;

import com.ngo.event.dto.response.EventDashboardResponse;
import com.ngo.event.dto.response.EventWiseSummaryResponse;

public interface EventDashboardService {

    EventDashboardResponse getDashboard();

    EventWiseSummaryResponse getEventSummary(Long eventId);
}
