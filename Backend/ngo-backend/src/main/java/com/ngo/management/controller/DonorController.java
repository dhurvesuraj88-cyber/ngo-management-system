package com.ngo.management.controller;

import com.ngo.management.model.Donor;
import com.ngo.management.repository.DonorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/donors")
@CrossOrigin(origins = "*")
public class DonorController {

    private final DonorRepository donorRepo;

    public DonorController(DonorRepository donorRepo) {
        this.donorRepo = donorRepo;
    }

    @GetMapping
    public List<Donor> getAllDonors(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status) {
        return donorRepo.findAll().stream()
                .filter(d -> search == null || search.trim().isEmpty() ||
                        d.getName().toLowerCase().contains(search.toLowerCase()) ||
                        d.getEmail().toLowerCase().contains(search.toLowerCase()) ||
                        (d.getCity() != null && d.getCity().toLowerCase().contains(search.toLowerCase())))
                .filter(d -> type == null || type.trim().isEmpty() || "All".equalsIgnoreCase(type) || d.getType().equalsIgnoreCase(type))
                .filter(d -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || d.getStatus().equalsIgnoreCase(status))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Donor> getDonorById(@PathVariable Long id) {
        return donorRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Donor createDonor(@RequestBody Donor donor) {
        if (donor.getTotalDonated() == null) donor.setTotalDonated(0.0);
        if (donor.getDonationCount() == null) donor.setDonationCount(0);
        if (donor.getStatus() == null) donor.setStatus("Active");
        return donorRepo.save(donor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Donor> updateDonor(@PathVariable Long id, @RequestBody Donor updated) {
        return donorRepo.findById(id).map(d -> {
            d.setName(updated.getName());
            d.setEmail(updated.getEmail());
            d.setPhone(updated.getPhone());
            d.setType(updated.getType());
            d.setPanNumber(updated.getPanNumber());
            d.setTotalDonated(updated.getTotalDonated());
            d.setDonationCount(updated.getDonationCount());
            d.setStatus(updated.getStatus());
            d.setCity(updated.getCity());
            d.setDonorHistory(updated.getDonorHistory());
            d.setDonorFrequency(updated.getDonorFrequency());
            d.setCommunicationLogs(updated.getCommunicationLogs());
            d.setBirthdayDate(updated.getBirthdayDate());
            d.setAnniversaryDate(updated.getAnniversaryDate());
            d.setDonorSegment(updated.getDonorSegment());
            return ResponseEntity.ok(donorRepo.save(d));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDonor(@PathVariable Long id) {
        if (donorRepo.existsById(id)) {
            donorRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
