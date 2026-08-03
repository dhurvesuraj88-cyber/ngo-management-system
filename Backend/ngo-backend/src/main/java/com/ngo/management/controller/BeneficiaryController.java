package com.ngo.management.controller;

import com.ngo.management.model.Beneficiary;
import com.ngo.management.repository.BeneficiaryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/beneficiaries")
@CrossOrigin(origins = "*")
public class BeneficiaryController {

    private final BeneficiaryRepository beneficiaryRepo;

    public BeneficiaryController(BeneficiaryRepository beneficiaryRepo) {
        this.beneficiaryRepo = beneficiaryRepo;
    }

    @GetMapping
    public List<Beneficiary> getAllBeneficiaries(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status) {
        return beneficiaryRepo.findAll().stream()
                .filter(b -> search == null || search.trim().isEmpty() ||
                        (b.getName() != null && b.getName().toLowerCase().contains(search.toLowerCase())) ||
                        (b.getLocation() != null && b.getLocation().toLowerCase().contains(search.toLowerCase())) ||
                        (b.getSupportProvided() != null && b.getSupportProvided().toLowerCase().contains(search.toLowerCase())))
                .filter(b -> category == null || category.trim().isEmpty() || "All".equalsIgnoreCase(category) || (b.getCategory() != null && b.getCategory().equalsIgnoreCase(category)))
                .filter(b -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (b.getStatus() != null && b.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Beneficiary> getBeneficiaryById(@PathVariable Long id) {
        return beneficiaryRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Beneficiary createBeneficiary(@RequestBody Beneficiary beneficiary) {
        if (beneficiary.getRegisteredDate() == null) beneficiary.setRegisteredDate(LocalDate.now());
        if (beneficiary.getStatus() == null) beneficiary.setStatus("Active");
        if (beneficiary.getAadhaarMasked() == null && beneficiary.getAadhaarNo() != null) {
            beneficiary.setAadhaarMasked("XXXX-XXXX-" + (beneficiary.getAadhaarNo().length() >= 4 ? beneficiary.getAadhaarNo().substring(beneficiary.getAadhaarNo().length() - 4) : "4521"));
        }
        return beneficiaryRepo.save(beneficiary);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Beneficiary> updateBeneficiary(@PathVariable Long id, @RequestBody Beneficiary updated) {
        return beneficiaryRepo.findById(id).map(b -> {
            b.setName(updated.getName());
            b.setAge(updated.getAge());
            b.setGender(updated.getGender());
            b.setCategory(updated.getCategory());
            b.setLocation(updated.getLocation());
            b.setAadhaarMasked(updated.getAadhaarMasked());
            b.setFamilyDetails(updated.getFamilyDetails());
            b.setSupportProvided(updated.getSupportProvided());
            b.setStatus(updated.getStatus());
            b.setAadhaarNo(updated.getAadhaarNo());
            b.setPanNumber(updated.getPanNumber());
            b.setEducationDetails(updated.getEducationDetails());
            b.setFinancialStatus(updated.getFinancialStatus());
            b.setCaseHistory(updated.getCaseHistory());
            b.setSupportHistory(updated.getSupportHistory());
            b.setHealthInformation(updated.getHealthInformation());
            return ResponseEntity.ok(beneficiaryRepo.save(b));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBeneficiary(@PathVariable Long id) {
        if (beneficiaryRepo.existsById(id)) {
            beneficiaryRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
