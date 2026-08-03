package com.ngo.management.controller;

import com.ngo.management.model.Donation;
import com.ngo.management.repository.DonationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin(origins = "*")
public class DonationController {

    private final DonationRepository donationRepo;

    public DonationController(DonationRepository donationRepo) {
        this.donationRepo = donationRepo;
    }

    @GetMapping
    public List<Donation> getAllDonations(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String method,
            @RequestParam(required = false) String status) {
        return donationRepo.findAll().stream()
                .filter(d -> search == null || search.trim().isEmpty() ||
                        (d.getDonorName() != null && d.getDonorName().toLowerCase().contains(search.toLowerCase())) ||
                        (d.getReceiptNo() != null && d.getReceiptNo().toLowerCase().contains(search.toLowerCase())) ||
                        (d.getCampaignName() != null && d.getCampaignName().toLowerCase().contains(search.toLowerCase())))
                .filter(d -> method == null || method.trim().isEmpty() || "All".equalsIgnoreCase(method) || (d.getPaymentMethod() != null && d.getPaymentMethod().equalsIgnoreCase(method)))
                .filter(d -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (d.getStatus() != null && d.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Donation> getDonationById(@PathVariable Long id) {
        return donationRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Donation createDonation(@RequestBody Donation donation) {
        if (donation.getReceiptNo() == null) {
            donation.setReceiptNo("RCP-2026-" + String.format("%03d", System.currentTimeMillis() % 1000));
        }
        if (donation.getDonationDate() == null) donation.setDonationDate(LocalDate.now());
        if (donation.getStatus() == null) donation.setStatus("Completed");
        if (donation.getIsAnonymous() == null) donation.setIsAnonymous(false);
        if (donation.getDonationType() == null) donation.setDonationType("One-Time Donation");
        if (donation.getIsCertificateIssued() == null) donation.setIsCertificateIssued(true);
        if (donation.getCertificateNumber() == null) {
            donation.setCertificateNumber("CERT-80G-2026-" + String.format("%04d", (int)(Math.random() * 9000 + 1000)));
        }
        if (donation.getCertificateUrl() == null) {
            donation.setCertificateUrl("https://sanwaad.org/certificates/80G_" + donation.getReceiptNo() + ".pdf");
        }
        return donationRepo.save(donation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Donation> updateDonation(@PathVariable Long id, @RequestBody Donation updated) {
        return donationRepo.findById(id).map(d -> {
            d.setDonorName(updated.getDonorName());
            d.setDonorEmail(updated.getDonorEmail());
            d.setAmount(updated.getAmount());
            d.setPaymentMethod(updated.getPaymentMethod());
            d.setCampaignName(updated.getCampaignName());
            d.setDonationDate(updated.getDonationDate());
            d.setIs80GRequested(updated.getIs80GRequested());
            d.setStatus(updated.getStatus());
            d.setIsAnonymous(updated.getIsAnonymous());
            d.setDonationType(updated.getDonationType());
            d.setCertificateNumber(updated.getCertificateNumber());
            d.setCertificateUrl(updated.getCertificateUrl());
            d.setIsCertificateIssued(updated.getIsCertificateIssued());
            return ResponseEntity.ok(donationRepo.save(d));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDonation(@PathVariable Long id) {
        if (donationRepo.existsById(id)) {
            donationRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
