package com.ngo.employeemanagement.serviceimpl;

import com.ngo.employeemanagement.dto.request.EmployeeAttendanceRequest;
import com.ngo.employeemanagement.dto.response.EmployeeAttendanceResponse;
import com.ngo.employeemanagement.entity.EmployeeAttendance;
import com.ngo.employeemanagement.repository.EmployeeAttendanceRepository;
import com.ngo.employeemanagement.service.EmployeeAttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeAttendanceServiceImpl implements EmployeeAttendanceService {

    private final EmployeeAttendanceRepository employeeAttendanceRepository;

    @Override
    public EmployeeAttendanceResponse createAttendance(EmployeeAttendanceRequest request) {

        EmployeeAttendance attendance = new EmployeeAttendance();

        BeanUtils.copyProperties(request, attendance);

        EmployeeAttendance savedAttendance =
                employeeAttendanceRepository.save(attendance);

        return mapToResponse(savedAttendance);
    }

    @Override
    public EmployeeAttendanceResponse updateAttendance(Long attendanceId,
                                                       EmployeeAttendanceRequest request) {

        EmployeeAttendance attendance = employeeAttendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance record not found."));

        BeanUtils.copyProperties(request, attendance,
                "attendanceId", "createdAt");

        EmployeeAttendance updatedAttendance =
                employeeAttendanceRepository.save(attendance);

        return mapToResponse(updatedAttendance);
    }

    @Override
    public EmployeeAttendanceResponse getAttendanceById(Long attendanceId) {

        EmployeeAttendance attendance = employeeAttendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance record not found."));

        return mapToResponse(attendance);
    }

    @Override
    public List<EmployeeAttendanceResponse> getAllAttendance() {

        return employeeAttendanceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeAttendanceResponse> getAttendanceByEmployee(Long employeeId) {

        return employeeAttendanceRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAttendance(Long attendanceId) {

        EmployeeAttendance attendance = employeeAttendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new RuntimeException("Attendance record not found."));

        employeeAttendanceRepository.delete(attendance);
    }

    /**
     * Convert Entity to Response DTO
     */
    private EmployeeAttendanceResponse mapToResponse(EmployeeAttendance attendance) {

        EmployeeAttendanceResponse response = new EmployeeAttendanceResponse();

        BeanUtils.copyProperties(attendance, response);

        return response;
    }
}