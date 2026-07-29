package com.ngo.volunteer.serviceImpl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ngo.volunteer.dto.request.VolunteerAttendanceRequest;
import com.ngo.volunteer.dto.response.VolunteerAttendanceResponse;
import com.ngo.volunteer.entity.VolunteerAttendance;
import com.ngo.volunteer.repository.VolunteerAttendanceRepository;
import com.ngo.volunteer.service.VolunteerAttendanceService;

@Service
public class VolunteerAttendanceServiceImpl
        implements VolunteerAttendanceService {

    private final VolunteerAttendanceRepository repository;

    public VolunteerAttendanceServiceImpl(
            VolunteerAttendanceRepository repository) {

        this.repository = repository;
    }

    @Override
    public VolunteerAttendanceResponse createAttendance(
            VolunteerAttendanceRequest request) {

        VolunteerAttendance attendance =
                new VolunteerAttendance();

        attendance.setVolunteerId(
                request.getVolunteerId());

        attendance.setAttendanceDate(
                request.getAttendanceDate());

        attendance.setCheckIn(
                request.getCheckIn());

        attendance.setCheckOut(
                request.getCheckOut());

        attendance.setWorkingHours(
                request.getWorkingHours());

        attendance.setAttendanceStatus(
                request.getAttendanceStatus());

        attendance.setRemarks(
                request.getRemarks());

        VolunteerAttendance saved =
                repository.save(attendance);

        return mapToResponse(saved);
    }

    @Override
    public VolunteerAttendanceResponse getAttendanceById(
            Long attendanceId) {

        VolunteerAttendance attendance =
                repository.findById(attendanceId)
                .orElseThrow(() ->
                new RuntimeException(
                "Attendance Not Found"));

        return mapToResponse(attendance);
    }

    @Override
    public List<VolunteerAttendanceResponse> getAllAttendance() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<VolunteerAttendanceResponse> getAttendanceByVolunteerId(
            Long volunteerId) {

        return repository.findByVolunteerId(volunteerId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VolunteerAttendanceResponse updateAttendance(
            Long attendanceId,
            VolunteerAttendanceRequest request) {

        VolunteerAttendance attendance =
                repository.findById(attendanceId)
                .orElseThrow(() ->
                new RuntimeException(
                "Attendance Not Found"));

        attendance.setVolunteerId(
                request.getVolunteerId());

        attendance.setAttendanceDate(
                request.getAttendanceDate());

        attendance.setCheckIn(
                request.getCheckIn());

        attendance.setCheckOut(
                request.getCheckOut());

        attendance.setWorkingHours(
                request.getWorkingHours());

        attendance.setAttendanceStatus(
                request.getAttendanceStatus());

        attendance.setRemarks(
                request.getRemarks());

        VolunteerAttendance updated =
                repository.save(attendance);

        return mapToResponse(updated);
    }

    @Override
    public void deleteAttendance(Long attendanceId) {

        repository.deleteById(attendanceId);
    }

    private VolunteerAttendanceResponse mapToResponse(
            VolunteerAttendance attendance) {

        VolunteerAttendanceResponse response =
                new VolunteerAttendanceResponse();

        response.setAttendanceId(
                attendance.getAttendanceId());

        response.setVolunteerId(
                attendance.getVolunteerId());

        response.setAttendanceDate(
                attendance.getAttendanceDate());

        response.setCheckIn(
                attendance.getCheckIn());

        response.setCheckOut(
                attendance.getCheckOut());

        response.setWorkingHours(
                attendance.getWorkingHours());

        response.setAttendanceStatus(
                attendance.getAttendanceStatus());

        response.setRemarks(
                attendance.getRemarks());

        response.setCreatedAt(
                attendance.getCreatedAt());

        response.setUpdatedAt(
                attendance.getUpdatedAt());

        return response;
    }

}