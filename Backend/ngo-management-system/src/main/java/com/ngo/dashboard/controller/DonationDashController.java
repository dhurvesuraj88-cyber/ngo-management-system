package com.ngo.dashboard.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.ngo.dashboard.entity.DonationMaster;
import com.ngo.dashboard.service.DonationService;


import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/dash/donations")
@RequiredArgsConstructor
@CrossOrigin("*")
public class DonationDashController {


    private final DonationService donationService;



    @PostMapping
    public ResponseEntity<DonationMaster> createDonation(
            @RequestBody DonationMaster donation) {

        return new ResponseEntity<>(
                donationService.createDonation(donation),
                HttpStatus.CREATED
        );
    }



    @GetMapping
    public ResponseEntity<List<DonationMaster>> getAllDonations(){

        return ResponseEntity.ok(
                donationService.getAllDonations()
        );
    }



    @GetMapping("/{id}")
    public ResponseEntity<DonationMaster> getDonationById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                donationService.getDonationById(id)
        );
    }



    @PutMapping("/{id}")
    public ResponseEntity<DonationMaster> updateDonation(
            @PathVariable Long id,
            @RequestBody DonationMaster donation){


        return ResponseEntity.ok(
                donationService.updateDonation(id, donation)
        );
    }




    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDonation(
            @PathVariable Long id){

        donationService.deleteDonation(id);

        return ResponseEntity.ok(
                "Donation deleted successfully"
        );
    }



    @GetMapping("/donor/{donorId}")
    public ResponseEntity<List<DonationMaster>> getByDonor(
            @PathVariable Long donorId){

        return ResponseEntity.ok(
                donationService.getDonationsByDonor(donorId)
        );
    }

}