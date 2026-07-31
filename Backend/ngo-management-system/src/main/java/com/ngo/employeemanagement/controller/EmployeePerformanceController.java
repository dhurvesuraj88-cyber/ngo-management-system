package com.ngo.employeemanagement.controller;

import com.ngo.employeemanagement.dto.request.EmployeePerformanceRequest;
import com.ngo.employeemanagement.dto.response.EmployeePerformanceResponse;
import com.ngo.employeemanagement.service.EmployeePerformanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee-performance")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeePerformanceController {

    private final EmployeePerformanceService employeePerformanceService;

    @PostMapping
    public EmployeePerformanceResponse createPerformance(@RequestBody EmployeePerformanceRequest request) {
        return employeePerformanceService.createPerformance(request);
    }

    @PutMapping("/{id}")
    public EmployeePerformanceResponse updatePerformance(@PathVariable Long id,
                                                         @RequestBody EmployeePerformanceRequest request) {
        return employeePerformanceService.updatePerformance(id, request);
    }

    @GetMapping("/{id}")
    public EmployeePerformanceResponse getPerformanceById(@PathVariable Long id) {
        return employeePerformanceService.getPerformanceById(id);
    }

    @GetMapping
    public List<EmployeePerformanceResponse> getAllPerformance() {
        return employeePerformanceService.getAllPerformance();
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeePerformanceResponse> getPerformanceByEmployee(@PathVariable Long employeeId) {
        return employeePerformanceService.getPerformanceByEmployee(employeeId);
    }

    @DeleteMapping("/{id}")
    public String deletePerformance(@PathVariable Long id) {
        employeePerformanceService.deletePerformance(id);
        return "Employee Performance deleted successfully.";
    }
}