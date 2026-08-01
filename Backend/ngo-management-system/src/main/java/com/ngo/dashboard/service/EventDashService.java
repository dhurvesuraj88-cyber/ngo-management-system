package com.ngo.dashboard.service;

import java.time.LocalDate;
import java.util.List;

import com.ngo.dashboard.entity.EventMaster;

public interface EventDashService {

    EventMaster createEvent(EventMaster event);

    List<EventMaster> getAllEvents();

    EventMaster getEventById(Long id);

    EventMaster updateEvent(Long id, EventMaster event);

    void deleteEvent(Long id);

    List<EventMaster> getUpcomingEvents();

    List<EventMaster> getEventsByDateRange(
            LocalDate startDate,
            LocalDate endDate
    );

}