package com.ngo.dashboard.serviceIMPL;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ngo.dashboard.entity.EventMaster;
import com.ngo.dashboard.enums.EventStatus;
import com.ngo.dashboard.repository.EventDashRepository;
import com.ngo.dashboard.service.EventDashService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class EventDashServiceImpl implements EventDashService {


    private final EventDashRepository eventRepository;



    @Override
    public EventMaster createEvent(EventMaster event) {

        return eventRepository.save(event);
    }



    @Override
    public List<EventMaster> getAllEvents() {

        return eventRepository.findAll();
    }



    @Override
    public EventMaster getEventById(Long id) {

        return eventRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException(
                       "Event not found with id : " + id
                    )
                );
    }



    @Override
    public EventMaster updateEvent(Long id, EventMaster event) {


        EventMaster existing = getEventById(id);


        existing.setEventName(event.getEventName());
        existing.setEventType(event.getEventType());
        existing.setEventDate(event.getEventDate());
        existing.setStartTime(event.getStartTime());
        existing.setEndTime(event.getEndTime());
        existing.setVenue(event.getVenue());
        existing.setOrganizerId(event.getOrganizerId());
        existing.setStatus(event.getStatus());


        return eventRepository.save(existing);
    }




    @Override
    public void deleteEvent(Long id) {

        EventMaster event = getEventById(id);

        eventRepository.delete(event);
    }




    @Override
    public List<EventMaster> getUpcomingEvents() {

        return eventRepository.findByStatus(
                EventStatus.UPCOMING
        );
    }





    @Override
    public List<EventMaster> getEventsByDateRange(
            LocalDate startDate,
            LocalDate endDate) {

        return eventRepository
                .findByEventDateBetween(startDate, endDate);
    }

}