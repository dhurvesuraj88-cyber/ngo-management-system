package com.ngo.volunteer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.volunteer.entity.VolunteerPerformance;

@Repository
public interface VolunteerPerformanceRepository
        extends JpaRepository<VolunteerPerformance, Long> {

    List<VolunteerPerformance> findByVolunteerId(Long volunteerId);

}