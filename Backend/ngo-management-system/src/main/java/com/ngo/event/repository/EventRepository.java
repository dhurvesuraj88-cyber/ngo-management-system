package com.ngo.event.repository;

import com.ngo.event.entity.Event;
import com.ngo.event.entity.enums.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EventRepository extends JpaRepository<Event, Long>, JpaSpecificationExecutor<Event> {

    Optional<Event> findByIdAndDeletedFalse(Long id);

    boolean existsByEventCode(String eventCode);

    List<Event> findByDeletedFalse();

    long countByDeletedFalseAndEventStatus(EventStatus eventStatus);

    long countByDeletedFalse();

    @Query("select count(e) from Event e where e.deleted = false and e.startDate >= :today "
            + "and e.eventStatus not in :excludedStatuses")
    long countUpcoming(@Param("today") LocalDate today, @Param("excludedStatuses") List<EventStatus> excludedStatuses);
}
