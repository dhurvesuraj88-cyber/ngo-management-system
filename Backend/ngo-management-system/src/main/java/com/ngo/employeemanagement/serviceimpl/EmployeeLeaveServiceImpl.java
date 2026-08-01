package com.ngo.employeemanagement.serviceimpl;

import com.ngo.employeemanagement.dto.request.EmployeeLeaveRequest;
import com.ngo.employeemanagement.dto.response.EmployeeLeaveResponse;
import com.ngo.employeemanagement.entity.EmployeeLeave;
import com.ngo.employeemanagement.entity.LeaveStatus;
import com.ngo.employeemanagement.repository.EmployeeLeaveRepository;
import com.ngo.employeemanagement.service.EmployeeLeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeLeaveServiceImpl implements EmployeeLeaveService {

    private final EmployeeLeaveRepository employeeLeaveRepository;

    @Override
    public EmployeeLeaveResponse applyLeave(EmployeeLeaveRequest request) {

        EmployeeLeave employeeLeave = new EmployeeLeave();

        BeanUtils.copyProperties(request, employeeLeave);

        if (request.getLeaveStatus() != null) {
            employeeLeave.setLeaveStatus(
                    LeaveStatus.valueOf(request.getLeaveStatus().toUpperCase()));
        }

        EmployeeLeave savedLeave = employeeLeaveRepository.save(employeeLeave);

        return mapToResponse(savedLeave);
    }

    @Override
    public EmployeeLeaveResponse updateLeave(Long leaveId, EmployeeLeaveRequest request) {

        EmployeeLeave employeeLeave = employeeLeaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave record not found."));

        BeanUtils.copyProperties(request, employeeLeave,
                "leaveId", "createdAt");

        if (request.getLeaveStatus() != null) {
            employeeLeave.setLeaveStatus(
                    LeaveStatus.valueOf(request.getLeaveStatus().toUpperCase()));
        }

        EmployeeLeave updatedLeave = employeeLeaveRepository.save(employeeLeave);

        return mapToResponse(updatedLeave);
    }

    @Override
    public EmployeeLeaveResponse getLeaveById(Long leaveId) {

        EmployeeLeave employeeLeave = employeeLeaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave record not found."));

        return mapToResponse(employeeLeave);
    }

    @Override
    public List<EmployeeLeaveResponse> getAllLeaves() {

        return employeeLeaveRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeLeaveResponse> getLeavesByEmployee(Long employeeId) {

        return employeeLeaveRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteLeave(Long leaveId) {

        EmployeeLeave employeeLeave = employeeLeaveRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave record not found."));

        employeeLeaveRepository.delete(employeeLeave);
    }

    private EmployeeLeaveResponse mapToResponse(EmployeeLeave employeeLeave) {

        EmployeeLeaveResponse response = new EmployeeLeaveResponse();

        BeanUtils.copyProperties(employeeLeave, response);

        if (employeeLeave.getLeaveStatus() != null) {
            response.setLeaveStatus(employeeLeave.getLeaveStatus().name());
        }

        return response;
    }
}