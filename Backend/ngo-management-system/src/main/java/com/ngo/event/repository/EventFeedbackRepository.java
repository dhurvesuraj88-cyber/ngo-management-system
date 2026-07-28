package com.ngo.event.repository;

import com.ngo.event.entity.EventFeedback;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventFeedbackRepository extends JpaRepository<EventFeedback, Long> {

    Optional<EventFeedback> findByIdAndDeletedFalse(Long id);

    Optional<EventFeedback> findByEventIdAndIdAndDeletedFalse(Long eventId, Long feedbackId);

    List<EventFeedback> findByEventIdAndDeletedFalse(Long eventId);

    Page<EventFeedback> findByEventIdAndDeletedFalse(Long eventId, Pageable pageable);

    long countByEventIdAndDeletedFalse(Long eventId);

    @Query("select avg(f.overallRating) from EventFeedback f where f.event.id = :eventId and f.deleted = false")
    Double averageOverallRatingByEventId(@Param("eventId") Long eventId);
}
