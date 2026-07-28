package com.ngo.donormanagment.service;

 

import java.util.List;

import com.ngo.donormanagment.dto.IndividualDonorRequest;
import com.ngo.donormanagment.dto.IndividualDonorResponse;



public interface IndividualDonorService {


    // Create Individual Donor
    IndividualDonorResponse create(
            IndividualDonorRequest request
    );



    // Get All Individual Donors
    List<IndividualDonorResponse> getAll();



    // Get Individual Donor By Id
    IndividualDonorResponse getById(
            Long id
    );



    // Update Individual Donor
    IndividualDonorResponse update(
            Long id,
            IndividualDonorRequest request
    );



    // Delete Individual Donor
    void delete(
            Long id
    );


}