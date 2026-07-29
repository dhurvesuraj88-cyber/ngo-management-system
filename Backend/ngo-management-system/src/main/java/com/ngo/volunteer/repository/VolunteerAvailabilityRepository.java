package com.ngo.volunteer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.volunteer.entity.VolunteerAvailability;

@Repository
public interface VolunteerAvailabilityRepository
        extends JpaRepository<VolunteerAvailability, Long> {

    List<VolunteerAvailability> findByVolunteerId(
            Long volunteerId);

    List<VolunteerAvailability> findByDayOfWeek(
            String dayOfWeek);

}