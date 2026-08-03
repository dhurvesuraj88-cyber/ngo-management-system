package com.ngo.management.controller;

import com.ngo.management.model.Campaign;
import com.ngo.management.repository.CampaignRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/campaigns")
@CrossOrigin(origins = "*")
public class CampaignController {

    private final CampaignRepository campaignRepo;

    public CampaignController(CampaignRepository campaignRepo) {
        this.campaignRepo = campaignRepo;
    }

    @GetMapping
    public List<Campaign> getAllCampaigns(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status) {
        return campaignRepo.findAll().stream()
                .filter(c -> search == null || search.trim().isEmpty() ||
                        (c.getTitle() != null && c.getTitle().toLowerCase().contains(search.toLowerCase())) ||
                        (c.getDescription() != null && c.getDescription().toLowerCase().contains(search.toLowerCase())))
                .filter(c -> category == null || category.trim().isEmpty() || "All".equalsIgnoreCase(category) || (c.getCategory() != null && c.getCategory().equalsIgnoreCase(category)))
                .filter(c -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (c.getStatus() != null && c.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Campaign> getCampaignById(@PathVariable Long id) {
        return campaignRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Campaign createCampaign(@RequestBody Campaign campaign) {
        if (campaign.getRaisedAmount() == null) campaign.setRaisedAmount(0.0);
        if (campaign.getDonorCount() == null) campaign.setDonorCount(1);
        if (campaign.getStatus() == null) campaign.setStatus("Active");
        if (campaign.getUpiId() == null) campaign.setUpiId("sanwaad@sbi");
        if (campaign.getQrCodeUrl() == null) {
            campaign.setQrCodeUrl("https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=upi://pay?pa=sanwaad@sbi&pn=SANWAAD_FOUNDATION");
        }
        if (campaign.getSocialShareLinks() == null) campaign.setSocialShareLinks("#SanwaadFoundation #EducateIndia");
        if (campaign.getCampaignReportSummary() == null) campaign.setCampaignReportSummary("Campaign active with transparent fund tracking.");
        if (campaign.getImpactReportUrl() == null) {
            campaign.setImpactReportUrl("https://sanwaad.org/reports/impact_summary.pdf");
        }
        return campaignRepo.save(campaign);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Campaign> updateCampaign(@PathVariable Long id, @RequestBody Campaign updated) {
        return campaignRepo.findById(id).map(c -> {
            c.setTitle(updated.getTitle());
            c.setCategory(updated.getCategory());
            c.setTargetAmount(updated.getTargetAmount());
            c.setRaisedAmount(updated.getRaisedAmount());
            c.setStartDate(updated.getStartDate());
            c.setEndDate(updated.getEndDate());
            c.setStatus(updated.getStatus());
            c.setDescription(updated.getDescription());
            c.setImage(updated.getImage());
            c.setGoalStatus(updated.getGoalStatus());
            c.setDonorCount(updated.getDonorCount());
            c.setUpiId(updated.getUpiId());
            c.setQrCodeUrl(updated.getQrCodeUrl());
            c.setSocialShareLinks(updated.getSocialShareLinks());
            c.setCampaignReportSummary(updated.getCampaignReportSummary());
            c.setImpactReportUrl(updated.getImpactReportUrl());
            return ResponseEntity.ok(campaignRepo.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCampaign(@PathVariable Long id) {
        if (campaignRepo.existsById(id)) {
            campaignRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
