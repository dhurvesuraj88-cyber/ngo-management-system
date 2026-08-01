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

import com.ngo.csr.entity.CsrFundUtilization;
import com.ngo.csr.service.CsrFundUtilizationService;

@RestController
@RequestMapping("/api/csr/utilizations")
@CrossOrigin("*")
public class CsrFundUtilizationController {

    private final CsrFundUtilizationService service;

    public CsrFundUtilizationController(CsrFundUtilizationService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CsrFundUtilization> recordUtilization(@RequestBody CsrFundUtilization utilization) {
        return new ResponseEntity<>(service.recordUtilization(utilization), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CsrFundUtilization>> getAllUtilizations() {
        return ResponseEntity.ok(service.getAllUtilizations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CsrFundUtilization> getUtilizationById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getUtilizationById(id));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<CsrFundUtilization>> getUtilizationsByProjectId(@PathVariable Long projectId) {
        return ResponseEntity.ok(service.getUtilizationsByProjectId(projectId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CsrFundUtilization> updateUtilization(@PathVariable Long id, @RequestBody CsrFundUtilization utilization) {
        return ResponseEntity.ok(service.updateUtilization(id, utilization));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUtilization(@PathVariable Long id) {
        service.deleteUtilization(id);
        return ResponseEntity.ok("CSR Fund Utilization record deleted successfully.");
    }
}
