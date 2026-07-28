package com.ngo.event.repository;

import com.ngo.event.entity.EventAttendance;
import com.ngo.event.entity.enums.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EventAttendanceRepository extends JpaRepository<EventAttendance, Long> {

    Optional<EventAttendance> findByIdAndDeletedFalse(Long id);

    Optional<EventAttendance> findByRegistrationIdAndDeletedFalse(Long registrationId);

    boolean existsByRegistrationIdAndDeletedFalse(Long registrationId);

    List<EventAttendance> findByRegistration_Event_IdAndDeletedFalse(Long eventId);

    long countByRegistration_Event_IdAndDeletedFalse(Long eventId);

    long countByRegistration_Event_IdAndAttendanceStatusAndDeletedFalse(Long eventId, AttendanceStatus attendanceStatus);

    long countByAttendanceStatusAndDeletedFalse(AttendanceStatus attendanceStatus);

    long countByDeletedFalse();
}
