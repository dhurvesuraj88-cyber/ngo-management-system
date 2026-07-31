package com.ngo.csr.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.csr.service.CsrReportService;

@RestController
@RequestMapping("/api/csr/reports")
@CrossOrigin("*")
public class CsrReportController {

    private final CsrReportService service;

    public CsrReportController(CsrReportService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CsrReport> createReport(@RequestBody CsrReport report) {
        return new ResponseEntity<>(service.createReport(report), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CsrReport>> getAllReports() {
        return ResponseEntity.ok(service.getAllReports());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CsrReport> getReportById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getReportById(id));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<CsrReport>> getReportsByProjectId(@PathVariable Long projectId) {
        return ResponseEntity.ok(service.getReportsByProjectId(projectId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CsrReport> updateReport(@PathVariable Long id, @RequestBody CsrReport report) {
        return ResponseEntity.ok(service.updateReport(id, report));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReport(@PathVariable Long id) {
        service.deleteReport(id);
        return ResponseEntity.ok("CSR Report deleted successfully.");
    }
}
