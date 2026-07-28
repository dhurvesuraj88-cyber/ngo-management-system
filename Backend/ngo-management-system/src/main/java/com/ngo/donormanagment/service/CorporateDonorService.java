package com.ngo.donormanagment.service;

import java.util.List;

import com.ngo.donormanagment.dto.CorporateDonorRequest;
import com.ngo.donormanagment.entity.CorporateDonor;

public interface CorporateDonorService {

    CorporateDonor createDonor(CorporateDonorRequest request);

    List<CorporateDonor> getAll();

    CorporateDonor getById(Long id);

    CorporateDonor updateDonor(Long id, CorporateDonorRequest request);

    void delete(Long id);

}