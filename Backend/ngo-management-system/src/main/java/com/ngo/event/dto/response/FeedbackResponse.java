package com.ngo.event.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeedbackResponse {

    private Long id;

    private Long eventId;

    private String participantName;

    private Integer overallRating;

    private Integer venueRating;

    private Integer managementRating;

    private Integer speakerRating;

    private String comments;

    private LocalDate submittedDate;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
