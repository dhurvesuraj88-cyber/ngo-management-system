package com.ngo.donation.mapper;

import org.springframework.stereotype.Component;

import com.ngo.donation.dto.request.CreateOfflineCollectionRequest;
import com.ngo.donation.dto.response.OfflineCollectionResponse;
import com.ngo.donation.entity.DonationOfflineCollection;
import com.ngo.profile.entity.NgoBranch;

@Component
public class OfflineCollectionMapper {

    public DonationOfflineCollection toEntity(CreateOfflineCollectionRequest request, NgoBranch branch) {

        if (request == null) {
            return null;
        }

        return DonationOfflineCollection.builder()
                .collectionDate(request.getCollectionDate())
                .collectorName(request.getCollectorName())
                .remarks(request.getRemarks())
                .branch(branch)
                .build();
    }

    public void updateEntity(CreateOfflineCollectionRequest request, DonationOfflineCollection entity, NgoBranch branch) {

        if (request == null || entity == null) {
            return;
        }

        entity.setCollectionDate(request.getCollectionDate());
        entity.setCollectorName(request.getCollectorName());
        entity.setRemarks(request.getRemarks());
        entity.setBranch(branch);
    }

    public OfflineCollectionResponse toResponse(DonationOfflineCollection entity) {

        if (entity == null) {
            return null;
        }

        return OfflineCollectionResponse.builder()
                .id(entity.getId())
                .collectionDate(entity.getCollectionDate())
                .collectorName(entity.getCollectorName())
                .remarks(entity.getRemarks())
                .branchId(entity.getBranch() != null ? entity.getBranch().getId() : null)
                .branchName(entity.getBranch() != null ? entity.getBranch().getBranchName() : null)
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}
