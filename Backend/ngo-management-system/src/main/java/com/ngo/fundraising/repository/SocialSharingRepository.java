package com.ngo.fundraising.repository;

import com.ngo.fundraising.entity.SocialSharing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SocialSharingRepository extends JpaRepository<SocialSharing, Long> {

    Optional<SocialSharing> findByCampaignIdAndDeletedFalse(Long campaignId);

    boolean existsByCampaignIdAndDeletedFalse(Long campaignId);
}
