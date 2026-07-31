package com.ngo.employeemanagement.controller;

import com.ngo.employeemanagement.dto.request.EmployeeAttendanceRequest;
import com.ngo.employeemanagement.dto.response.EmployeeAttendanceResponse;
import com.ngo.employeemanagement.service.EmployeeAttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee-attendance")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeeAttendanceController {

    private final EmployeeAttendanceService service;

    @PostMapping
    public EmployeeAttendanceResponse create(@RequestBody EmployeeAttendanceRequest request) {
        return service.createAttendance(request);
    }

    @PutMapping("/{id}")
    public EmployeeAttendanceResponse update(@PathVariable Long id,
                                             @RequestBody EmployeeAttendanceRequest request) {
        return service.updateAttendance(id, request);
    }

    @GetMapping("/{id}")
    public EmployeeAttendanceResponse getById(@PathVariable Long id) {
        return service.getAttendanceById(id);
    }

    @GetMapping
    public List<EmployeeAttendanceResponse> getAll() {
        return service.getAllAttendance();
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeAttendanceResponse> getByEmployee(@PathVariable Long employeeId) {
        return service.getAttendanceByEmployee(employeeId);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteAttendance(id);
        return "Attendance deleted successfully.";
    }
}