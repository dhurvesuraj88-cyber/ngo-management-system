package com.ngo.management.controller;

import com.ngo.management.model.ComplianceDoc;
import com.ngo.management.repository.ComplianceDocRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/compliance")
@CrossOrigin(origins = "*")
public class ComplianceController {

    private final ComplianceDocRepository complianceRepo;

    public ComplianceController(ComplianceDocRepository complianceRepo) {
        this.complianceRepo = complianceRepo;
    }

    @GetMapping
    public List<ComplianceDoc> getAllDocs(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status) {
        return complianceRepo.findAll().stream()
                .filter(c -> search == null || search.trim().isEmpty() ||
                        (c.getDocName() != null && c.getDocName().toLowerCase().contains(search.toLowerCase())) ||
                        (c.getRegistrationNo() != null && c.getRegistrationNo().toLowerCase().contains(search.toLowerCase())) ||
                        (c.getIssuingAuthority() != null && c.getIssuingAuthority().toLowerCase().contains(search.toLowerCase())))
                .filter(c -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (c.getStatus() != null && c.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @PostMapping
    public ComplianceDoc createDoc(@RequestBody ComplianceDoc doc) {
        if (doc.getStatus() == null) doc.setStatus("Valid");
        return complianceRepo.save(doc);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ComplianceDoc> updateDoc(@PathVariable Long id, @RequestBody ComplianceDoc updated) {
        return complianceRepo.findById(id).map(c -> {
            c.setDocName(updated.getDocName());
            c.setDocType(updated.getDocType());
            c.setRegistrationNo(updated.getRegistrationNo());
            c.setIssueDate(updated.getIssueDate());
            c.setExpiryDate(updated.getExpiryDate());
            c.setIssuingAuthority(updated.getIssuingAuthority());
            c.setStatus(updated.getStatus());
            return ResponseEntity.ok(complianceRepo.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDoc(@PathVariable Long id) {
        if (complianceRepo.existsById(id)) {
            complianceRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
