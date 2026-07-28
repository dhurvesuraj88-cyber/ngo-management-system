package com.ngo.event.mapper;

import com.ngo.event.dto.request.CreateAttendanceRequest;
import com.ngo.event.dto.request.UpdateAttendanceRequest;
import com.ngo.event.dto.response.AttendanceResponse;
import com.ngo.event.entity.EventAttendance;
import com.ngo.event.entity.enums.AttendanceStatus;
import org.springframework.stereotype.Component;

@Component
public class AttendanceMapper {

    public EventAttendance toEntity(CreateAttendanceRequest request) {

        if (request == null) {
            return null;
        }

        return EventAttendance.builder()
                .checkInTime(request.getCheckInTime())
                .checkOutTime(request.getCheckOutTime())
                .attendanceStatus(request.getAttendanceStatus() != null
                        ? request.getAttendanceStatus() : AttendanceStatus.ABSENT)
                .remarks(request.getRemarks())
                .build();
    }

    public void updateEntity(UpdateAttendanceRequest request, EventAttendance entity) {

        if (request == null || entity == null) {
            return;
        }

        if (request.getCheckInTime() != null) {
            entity.setCheckInTime(request.getCheckInTime());
        }
        if (request.getCheckOutTime() != null) {
            entity.setCheckOutTime(request.getCheckOutTime());
        }
        if (request.getAttendanceStatus() != null) {
            entity.setAttendanceStatus(request.getAttendanceStatus());
        }
        if (request.getRemarks() != null) {
            entity.setRemarks(request.getRemarks());
        }
    }

    public AttendanceResponse toResponse(EventAttendance entity) {

        if (entity == null) {
            return null;
        }

        return AttendanceResponse.builder()
                .id(entity.getId())
                .registrationId(entity.getRegistration() != null ? entity.getRegistration().getId() : null)
                .checkInTime(entity.getCheckInTime())
                .checkOutTime(entity.getCheckOutTime())
                .attendanceStatus(entity.getAttendanceStatus())
                .remarks(entity.getRemarks())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
