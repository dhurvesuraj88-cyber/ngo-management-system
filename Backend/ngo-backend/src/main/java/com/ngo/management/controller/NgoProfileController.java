package com.ngo.management.controller;

import com.ngo.management.model.NgoProfile;
import com.ngo.management.repository.NgoProfileRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")
public class NgoProfileController {

    private final NgoProfileRepository profileRepo;

    public NgoProfileController(NgoProfileRepository profileRepo) {
        this.profileRepo = profileRepo;
    }

    @GetMapping
    public ResponseEntity<NgoProfile> getProfile() {
        List<NgoProfile> profiles = profileRepo.findAll();
        if (!profiles.isEmpty()) {
            return ResponseEntity.ok(profiles.get(0));
        } else {
            // Default profile fallback
            NgoProfile defaultProfile = new NgoProfile(
                    null,
                    "SANWAAD REHABILITATION CENTRE",
                    "DEL/TRUST/2018/88921",
                    "DL/2018/0192842",
                    "AAATS9981K",
                    "07AAATS9981K1Z5",
                    "12A/2021/DEL/981 (Valid till Mar 2026)",
                    "80G/2021/DEL/442 (Valid till Mar 2026)",
                    "03000214452022 (MHA Govt of India)",
                    "State Bank of India (Main Branch, New Delhi)",
                    "389201992812",
                    "SBIN0000691",
                    "14 Institutional Area, Lodhi Road, New Delhi - 110003",
                    "contact@sanwaad.org",
                    "+91 11 2468 9000",
                    "https://sanwaad.org",
                    "https://sanwaad.org/crm"
            );
            return ResponseEntity.ok(profileRepo.save(defaultProfile));
        }
    }

    @PostMapping
    public ResponseEntity<NgoProfile> saveOrUpdateProfile(@RequestBody NgoProfile profile) {
        List<NgoProfile> existing = profileRepo.findAll();
        if (!existing.isEmpty()) {
            NgoProfile current = existing.get(0);
            current.setNgoName(profile.getNgoName());
            current.setRegistrationNo(profile.getRegistrationNo());
            current.setDarpanId(profile.getDarpanId());
            current.setPanNumber(profile.getPanNumber());
            current.setGstNumber(profile.getGstNumber());
            current.setSec12A(profile.getSec12A());
            current.setSec80G(profile.getSec80G());
            current.setFcraReg(profile.getFcraReg());
            current.setBankName(profile.getBankName());
            current.setAccountNo(profile.getAccountNo());
            current.setIfsc(profile.getIfsc());
            current.setBranchAddress(profile.getBranchAddress());
            current.setEmail(profile.getEmail());
            current.setPhone(profile.getPhone());
            current.setWebsiteUrl(profile.getWebsiteUrl());
            current.setCrmUrl(profile.getCrmUrl());
            return ResponseEntity.ok(profileRepo.save(current));
        } else {
            return ResponseEntity.ok(profileRepo.save(profile));
        }
    }
}
