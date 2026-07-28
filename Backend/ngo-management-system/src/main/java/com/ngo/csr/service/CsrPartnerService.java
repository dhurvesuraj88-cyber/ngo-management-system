package com.ngo.csr.service;

import java.util.List;

import com.ngo.csr.entity.CsrPartnerMaster;

public interface CsrPartnerService {
    CsrPartnerMaster createPartner(CsrPartnerMaster partner);
    List<CsrPartnerMaster> getAllPartners();
    CsrPartnerMaster getPartnerById(Long id);
    CsrPartnerMaster updatePartner(Long id, CsrPartnerMaster partner);
    void deletePartner(Long id);
}
