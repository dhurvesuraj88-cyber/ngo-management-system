package com.ngo.employeemanagement.controller;

import com.ngo.employeemanagement.dto.request.EmployeeIdCardRequest;
import com.ngo.employeemanagement.dto.response.EmployeeIdCardResponse;
import com.ngo.employeemanagement.service.EmployeeIdCardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee-id-cards")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeeIdCardController {

    private final EmployeeIdCardService employeeIdCardService;

    @PostMapping
    public EmployeeIdCardResponse createIdCard(@RequestBody EmployeeIdCardRequest request) {
        return employeeIdCardService.createIdCard(request);
    }

    @PutMapping("/{id}")
    public EmployeeIdCardResponse updateIdCard(@PathVariable Long id,
                                               @RequestBody EmployeeIdCardRequest request) {
        return employeeIdCardService.updateIdCard(id, request);
    }

    @GetMapping("/{id}")
    public EmployeeIdCardResponse getIdCardById(@PathVariable Long id) {
        return employeeIdCardService.getIdCardById(id);
    }

    @GetMapping
    public List<EmployeeIdCardResponse> getAllIdCards() {
        return employeeIdCardService.getAllIdCards();
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeIdCardResponse> getIdCardsByEmployee(@PathVariable Long employeeId) {
        return employeeIdCardService.getIdCardsByEmployee(employeeId);
    }

    @DeleteMapping("/{id}")
    public String deleteIdCard(@PathVariable Long id) {
        employeeIdCardService.deleteIdCard(id);
        return "Employee ID Card deleted successfully.";
    }
}