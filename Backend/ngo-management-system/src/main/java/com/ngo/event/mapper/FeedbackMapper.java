package com.ngo.event.mapper;

import com.ngo.event.dto.request.CreateFeedbackRequest;
import com.ngo.event.dto.request.UpdateFeedbackRequest;
import com.ngo.event.dto.response.FeedbackResponse;
import com.ngo.event.entity.EventFeedback;
import org.springframework.stereotype.Component;

@Component
public class FeedbackMapper {

    public EventFeedback toEntity(CreateFeedbackRequest request) {

        if (request == null) {
            return null;
        }

        return EventFeedback.builder()
                .participantName(request.getParticipantName())
                .overallRating(request.getOverallRating())
                .venueRating(request.getVenueRating())
                .managementRating(request.getManagementRating())
                .speakerRating(request.getSpeakerRating())
                .comments(request.getComments())
                .submittedDate(request.getSubmittedDate())
                .build();
    }

    public void updateEntity(UpdateFeedbackRequest request, EventFeedback entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getParticipantName() != null) {
            entity.setParticipantName(request.getParticipantName());
        }
        if (request.getOverallRating() != null) {
            entity.setOverallRating(request.getOverallRating());
        }
        if (request.getVenueRating() != null) {
            entity.setVenueRating(request.getVenueRating());
        }
        if (request.getManagementRating() != null) {
            entity.setManagementRating(request.getManagementRating());
        }
        if (request.getSpeakerRating() != null) {
            entity.setSpeakerRating(request.getSpeakerRating());
        }
        if (request.getComments() != null) {
            entity.setComments(request.getComments());
        }
        if (request.getSubmittedDate() != null) {
            entity.setSubmittedDate(request.getSubmittedDate());
        }
    }

    public FeedbackResponse toResponse(EventFeedback entity) {

        if (entity == null) {
            return null;
        }

        return FeedbackResponse.builder()
                .id(entity.getId())
                .eventId(entity.getEvent() != null ? entity.getEvent().getId() : null)
                .participantName(entity.getParticipantName())
                .overallRating(entity.getOverallRating())
                .venueRating(entity.getVenueRating())
                .managementRating(entity.getManagementRating())
                .speakerRating(entity.getSpeakerRating())
                .comments(entity.getComments())
                .submittedDate(entity.getSubmittedDate())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
