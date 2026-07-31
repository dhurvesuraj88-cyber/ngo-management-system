package com.ngo.employeemanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ngo.employeemanagement.dto.request.EmployeePayrollRequest;
import com.ngo.employeemanagement.dto.response.EmployeePayrollResponse;
import com.ngo.employeemanagement.service.EmployeePayrollService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employee-payroll")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeePayrollController {

    private final EmployeePayrollService employeePayrollService;

    @PostMapping
    public EmployeePayrollResponse createPayroll(@RequestBody EmployeePayrollRequest request) {
        return employeePayrollService.createPayroll(request);
    }

    @PutMapping("/{id}")
    public EmployeePayrollResponse updatePayroll(@PathVariable Long id,
                                                 @RequestBody EmployeePayrollRequest request) {
        return employeePayrollService.updatePayroll(id, request);
    }

    @GetMapping("/{id}")
    public EmployeePayrollResponse getPayrollById(@PathVariable Long id) {
        return employeePayrollService.getPayrollById(id);
    }

    @GetMapping
    public List<EmployeePayrollResponse> getAllPayrolls() {
        return employeePayrollService.getAllPayrolls();
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeePayrollResponse> getPayrollByEmployee(@PathVariable Long employeeId) {
        return employeePayrollService.getPayrollByEmployee(employeeId);
    }

    @DeleteMapping("/{id}")
    public String deletePayroll(@PathVariable Long id) {
        employeePayrollService.deletePayroll(id);
        return "Payroll deleted successfully.";
    }
}