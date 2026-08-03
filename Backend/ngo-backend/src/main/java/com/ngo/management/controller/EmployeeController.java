package com.ngo.management.controller;

import com.ngo.management.model.Employee;
import com.ngo.management.repository.EmployeeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeRepository employeeRepo;

    public EmployeeController(EmployeeRepository employeeRepo) {
        this.employeeRepo = employeeRepo;
    }

    @GetMapping
    public List<Employee> getAllEmployees(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String status) {
        return employeeRepo.findAll().stream()
                .filter(e -> search == null || search.trim().isEmpty() ||
                        (e.getName() != null && e.getName().toLowerCase().contains(search.toLowerCase())) ||
                        (e.getEmpCode() != null && e.getEmpCode().toLowerCase().contains(search.toLowerCase())) ||
                        (e.getDesignation() != null && e.getDesignation().toLowerCase().contains(search.toLowerCase())))
                .filter(e -> department == null || department.trim().isEmpty() || "All".equalsIgnoreCase(department) || (e.getDepartment() != null && e.getDepartment().equalsIgnoreCase(department)))
                .filter(e -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (e.getStatus() != null && e.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        if (employee.getEmpCode() == null) {
            employee.setEmpCode("EMP-" + (100 + employeeRepo.count() + 1));
        }
        if (employee.getStatus() == null) employee.setStatus("Active");
        return employeeRepo.save(employee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @RequestBody Employee updated) {
        return employeeRepo.findById(id).map(e -> {
            e.setName(updated.getName());
            e.setEmail(updated.getEmail());
            e.setDepartment(updated.getDepartment());
            e.setDesignation(updated.getDesignation());
            e.setSalary(updated.getSalary());
            e.setStatus(updated.getStatus());
            return ResponseEntity.ok(employeeRepo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        if (employeeRepo.existsById(id)) {
            employeeRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
