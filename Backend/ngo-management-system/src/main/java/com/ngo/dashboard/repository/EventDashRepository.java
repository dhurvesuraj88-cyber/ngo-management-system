package com.ngo.dashboard.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.dashboard.entity.EventMaster;
import com.ngo.dashboard.enums.EventStatus;

@Repository
public interface EventDashRepository extends JpaRepository<EventMaster, Long> {

    List<EventMaster> findByStatus(EventStatus status);

    List<EventMaster> findByEventDate(LocalDate eventDate);

    List<EventMaster> findByOrganizerId(Long organizerId);

    List<EventMaster> findByEventDateBetween(LocalDate startDate, LocalDate endDate);

}