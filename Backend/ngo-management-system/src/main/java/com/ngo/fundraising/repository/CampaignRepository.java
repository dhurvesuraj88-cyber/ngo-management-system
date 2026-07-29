package com.ngo.fundraising.repository;

import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.entity.enums.CampaignStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long>, JpaSpecificationExecutor<Campaign> {

    Optional<Campaign> findByIdAndDeletedFalse(Long id);

    boolean existsByCampaignCode(String campaignCode);

    List<Campaign> findByDeletedFalse();

    long countByDeletedFalse();

    long countByDeletedFalseAndCampaignStatus(CampaignStatus campaignStatus);

    List<Campaign> findTop10ByDeletedFalseOrderByCurrentAmountDesc();
}
