package com.ngo.event.service;

import com.ngo.event.common.PageResponse;
import com.ngo.event.dto.request.CreateFeedbackRequest;
import com.ngo.event.dto.request.UpdateFeedbackRequest;
import com.ngo.event.dto.response.FeedbackResponse;
import org.springframework.data.domain.Pageable;

public interface EventFeedbackService {

    FeedbackResponse createFeedback(Long eventId, CreateFeedbackRequest request);

    FeedbackResponse updateFeedback(Long eventId, Long feedbackId, UpdateFeedbackRequest request);

    FeedbackResponse getFeedback(Long eventId, Long feedbackId);

    PageResponse<FeedbackResponse> getAllFeedback(Long eventId, Pageable pageable);

    void deleteFeedback(Long eventId, Long feedbackId);
}
