package com.ngo.volunteer.service;

import java.util.List;

import com.ngo.volunteer.dto.request.VolunteerAttendanceRequest;
import com.ngo.volunteer.dto.response.VolunteerAttendanceResponse;






public interface VolunteerAttendanceService {

    VolunteerAttendanceResponse createAttendance(
            VolunteerAttendanceRequest request);

    VolunteerAttendanceResponse getAttendanceById(
            Long attendanceId);

    List<VolunteerAttendanceResponse> getAllAttendance();

    List<VolunteerAttendanceResponse> getAttendanceByVolunteerId(
            Long volunteerId);

    VolunteerAttendanceResponse updateAttendance(
            Long attendanceId,
            VolunteerAttendanceRequest request);

    void deleteAttendance(Long attendanceId);

}