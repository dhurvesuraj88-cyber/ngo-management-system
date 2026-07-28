package com.ngo.event.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

/**
 * Feedback submitted by a participant for an {@link Event}. Owning
 * ("many") side of a many-to-one relationship back to {@code Event} via
 * the {@code event_id} foreign key on {@code event_feedback}.
 */
@Getter
@Setter
@ToString(exclude = "event")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "event_feedback",
        indexes = {
                @Index(name = "idx_feedback_event", columnList = "event_id")
        })
public class EventFeedback extends BaseEntity {

    @Column(name = "participant_name", nullable = false, length = 150)
    private String participantName;

    @Column(name = "overall_rating", nullable = false)
    private Integer overallRating;

    @Column(name = "venue_rating")
    private Integer venueRating;

    @Column(name = "management_rating")
    private Integer managementRating;

    @Column(name = "speaker_rating")
    private Integer speakerRating;

    @Column(name = "comments", columnDefinition = "TEXT")
    private String comments;

    @Column(name = "submitted_date")
    private LocalDate submittedDate;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;
}
