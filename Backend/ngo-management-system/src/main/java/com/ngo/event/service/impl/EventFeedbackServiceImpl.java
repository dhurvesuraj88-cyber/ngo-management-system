package com.ngo.event.service.impl;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateFeedbackRequest;
import com.ngo.event.dto.request.UpdateFeedbackRequest;
import com.ngo.event.dto.response.FeedbackResponse;
import com.ngo.event.entity.Event;
import com.ngo.event.entity.EventFeedback;
import com.ngo.event.exception.ResourceNotFoundException;
import com.ngo.event.mapper.FeedbackMapper;
import com.ngo.event.repository.EventFeedbackRepository;
import com.ngo.event.repository.EventRepository;
import com.ngo.event.service.EventFeedbackService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class EventFeedbackServiceImpl implements EventFeedbackService {

    private final EventRepository eventRepository;
    private final EventFeedbackRepository feedbackRepository;
    private final FeedbackMapper feedbackMapper;

    // ============================================================
    // PRIVATE HELPER
    // ============================================================

    private Event getEventEntity(Long eventId) {

        return eventRepository.findByIdAndDeletedFalse(eventId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Event", eventId));
    }

    private EventFeedback getFeedbackEntity(Long eventId, Long feedbackId) {

        return feedbackRepository.findByEventIdAndIdAndDeletedFalse(eventId, feedbackId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Feedback", feedbackId));
    }

    // ============================================================
    // FEEDBACK CRUD
    // ============================================================

    @Override
    public FeedbackResponse createFeedback(Long eventId, CreateFeedbackRequest request) {

        Event event = getEventEntity(eventId);

        EventFeedback feedback = feedbackMapper.toEntity(request);
        feedback.setEvent(event);

        feedback = feedbackRepository.save(feedback);

        return feedbackMapper.toResponse(feedback);
    }

    @Override
    public FeedbackResponse updateFeedback(Long eventId, Long feedbackId, UpdateFeedbackRequest request) {

        getEventEntity(eventId);

        EventFeedback feedback = getFeedbackEntity(eventId, feedbackId);

        feedbackMapper.updateEntity(request, feedback);

        feedback = feedbackRepository.save(feedback);

        return feedbackMapper.toResponse(feedback);
    }

    @Override
    @Transactional(readOnly = true)
    public FeedbackResponse getFeedback(Long eventId, Long feedbackId) {

        getEventEntity(eventId);

        return feedbackMapper.toResponse(getFeedbackEntity(eventId, feedbackId));
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<FeedbackResponse> getAllFeedback(Long eventId, Pageable pageable) {

        getEventEntity(eventId);

        Page<EventFeedback> page = feedbackRepository.findByEventIdAndDeletedFalse(eventId, pageable);

        return PageResponse.from(page.map(feedbackMapper::toResponse));
    }

    @Override
    public void deleteFeedback(Long eventId, Long feedbackId) {

        getEventEntity(eventId);

        EventFeedback feedback = getFeedbackEntity(eventId, feedbackId);

        feedback.setDeleted(true);

        feedbackRepository.save(feedback);
    }
}
