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

import com.ngo.csr.entity.CsrFund;
import com.ngo.csr.service.CsrFundService;

@RestController
@RequestMapping("/api/csr/funds")
@CrossOrigin("*")
public class CsrFundController {

    private final CsrFundService service;

    public CsrFundController(CsrFundService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CsrFund> recordFund(@RequestBody CsrFund fund) {
        return new ResponseEntity<>(service.recordFund(fund), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CsrFund>> getAllFunds() {
        return ResponseEntity.ok(service.getAllFunds());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CsrFund> getFundById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getFundById(id));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<CsrFund>> getFundsByProjectId(@PathVariable Long projectId) {
        return ResponseEntity.ok(service.getFundsByProjectId(projectId));
    }

    @GetMapping("/partner/{partnerId}")
    public ResponseEntity<List<CsrFund>> getFundsByPartnerId(@PathVariable Long partnerId) {
        return ResponseEntity.ok(service.getFundsByPartnerId(partnerId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CsrFund> updateFund(@PathVariable Long id, @RequestBody CsrFund fund) {
        return ResponseEntity.ok(service.updateFund(id, fund));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFund(@PathVariable Long id) {
        service.deleteFund(id);
        return ResponseEntity.ok("CSR Fund record deleted successfully.");
    }
}
