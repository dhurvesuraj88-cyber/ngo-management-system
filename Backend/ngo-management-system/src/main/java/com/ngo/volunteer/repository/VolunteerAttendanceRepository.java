
package com.ngo.volunteer.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.volunteer.entity.VolunteerAttendance;

@Repository
public interface VolunteerAttendanceRepository
        extends JpaRepository<VolunteerAttendance, Long> {

    // Get attendance by volunteer
    List<VolunteerAttendance> findByVolunteerId(Long volunteerId);

    // Get attendance by date
    List<VolunteerAttendance> findByAttendanceDate(LocalDate attendanceDate);

    // Get attendance by volunteer and date
    VolunteerAttendance findByVolunteerIdAndAttendanceDate(
            Long volunteerId,
            LocalDate attendanceDate);

}