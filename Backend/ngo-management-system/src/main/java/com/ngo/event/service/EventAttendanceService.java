package com.ngo.event.service;

import com.ngo.event.dto.request.CreateAttendanceRequest;
import com.ngo.event.dto.request.UpdateAttendanceRequest;
import com.ngo.event.dto.response.AttendanceResponse;

import java.util.List;

public interface EventAttendanceService {

    AttendanceResponse createAttendance(Long eventId, Long registrationId, CreateAttendanceRequest request);

    AttendanceResponse updateAttendance(Long eventId, Long registrationId, UpdateAttendanceRequest request);

    AttendanceResponse getAttendance(Long eventId, Long registrationId);

    List<AttendanceResponse> getAllAttendanceForEvent(Long eventId);

    void deleteAttendance(Long eventId, Long registrationId);
}
