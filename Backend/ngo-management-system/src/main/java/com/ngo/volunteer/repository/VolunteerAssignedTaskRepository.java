package com.ngo.volunteer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.volunteer.entity.VolunteerAssignedTask;

@Repository
public interface VolunteerAssignedTaskRepository
        extends JpaRepository<VolunteerAssignedTask, Long> {

    List<VolunteerAssignedTask> findByVolunteerId(Long volunteerId);

    List<VolunteerAssignedTask> findByTaskStatus(String taskStatus);

}