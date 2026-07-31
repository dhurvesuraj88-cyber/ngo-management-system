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

import com.ngo.csr.entity.CsrPartnerMaster;
import com.ngo.csr.service.CsrPartnerService;

@RestController
@RequestMapping("/api/csr/partners")
@CrossOrigin("*")
public class CsrPartnerController {

    private final CsrPartnerService service;

    public CsrPartnerController(CsrPartnerService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CsrPartnerMaster> createPartner(@RequestBody CsrPartnerMaster partner) {
        return new ResponseEntity<>(service.createPartner(partner), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CsrPartnerMaster>> getAllPartners() {
        return ResponseEntity.ok(service.getAllPartners());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CsrPartnerMaster> getPartnerById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPartnerById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CsrPartnerMaster> updatePartner(@PathVariable Long id, @RequestBody CsrPartnerMaster partner) {
        return ResponseEntity.ok(service.updatePartner(id, partner));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePartner(@PathVariable Long id) {
        service.deletePartner(id);
        return ResponseEntity.ok("CSR Partner deleted successfully.");
    }
}
