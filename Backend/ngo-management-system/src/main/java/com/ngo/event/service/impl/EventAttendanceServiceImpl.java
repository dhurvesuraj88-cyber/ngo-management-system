package com.ngo.event.service.impl;

import com.ngo.event.dto.request.CreateAttendanceRequest;
import com.ngo.event.dto.request.UpdateAttendanceRequest;
import com.ngo.event.dto.response.AttendanceResponse;
import com.ngo.event.entity.EventAttendance;
import com.ngo.event.entity.EventRegistration;
import com.ngo.event.entity.enums.RegistrationStatus;
import com.ngo.event.exception.BusinessRuleViolationException;
import com.ngo.event.exception.DuplicateResourceException;
import com.ngo.event.exception.ResourceNotFoundException;
import com.ngo.event.mapper.AttendanceMapper;
import com.ngo.event.repository.EventAttendanceRepository;
import com.ngo.event.repository.EventRegistrationRepository;
import com.ngo.event.service.EventAttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class EventAttendanceServiceImpl implements EventAttendanceService {

    private final EventRegistrationRepository registrationRepository;
    private final EventAttendanceRepository attendanceRepository;
    private final AttendanceMapper attendanceMapper;

    // ============================================================
    // PRIVATE HELPER
    // ============================================================

    private EventRegistration getRegistrationEntity(Long eventId, Long registrationId) {

        EventRegistration registration = registrationRepository.findByEventIdAndIdAndDeletedFalse(eventId, registrationId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Registration", registrationId));

        if (registration.getRegistrationStatus() == RegistrationStatus.CANCELLED) {
            throw new BusinessRuleViolationException(
                    "Cannot record attendance for a cancelled registration.");
        }

        return registration;
    }

    private EventAttendance getAttendanceEntity(Long eventId, Long registrationId) {

        getRegistrationEntity(eventId, registrationId);

        return attendanceRepository.findByRegistrationIdAndDeletedFalse(registrationId)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Attendance", registrationId));
    }

    // ============================================================
    // ATTENDANCE CRUD
    // ============================================================

    @Override
    public AttendanceResponse createAttendance(Long eventId, Long registrationId, CreateAttendanceRequest request) {

        EventRegistration registration = getRegistrationEntity(eventId, registrationId);

        if (attendanceRepository.existsByRegistrationIdAndDeletedFalse(registrationId)) {
            throw DuplicateResourceException.forField("Attendance", "registrationId", registrationId);
        }

        EventAttendance attendance = attendanceMapper.toEntity(request);
        attendance.setRegistration(registration);

        attendance = attendanceRepository.save(attendance);

        return attendanceMapper.toResponse(attendance);
    }

    @Override
    public AttendanceResponse updateAttendance(Long eventId, Long registrationId, UpdateAttendanceRequest request) {

        EventAttendance attendance = getAttendanceEntity(eventId, registrationId);

        attendanceMapper.updateEntity(request, attendance);

        attendance = attendanceRepository.save(attendance);

        return attendanceMapper.toResponse(attendance);
    }

    @Override
    @Transactional(readOnly = true)
    public AttendanceResponse getAttendance(Long eventId, Long registrationId) {

        return attendanceMapper.toResponse(getAttendanceEntity(eventId, registrationId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getAllAttendanceForEvent(Long eventId) {

        return attendanceRepository.findByRegistration_Event_IdAndDeletedFalse(eventId)
                .stream()
                .map(attendanceMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAttendance(Long eventId, Long registrationId) {

        EventAttendance attendance = getAttendanceEntity(eventId, registrationId);

        attendance.setDeleted(true);

        attendanceRepository.save(attendance);
    }
}
