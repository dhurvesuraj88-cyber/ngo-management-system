package com.ngo.fundraising.util;

import com.ngo.fundraising.entity.Campaign;
import com.ngo.fundraising.entity.enums.CampaignStatus;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Builds a dynamic {@link Specification} for filtering and searching
 * {@link Campaign} records, combining whichever optional criteria the
 * caller supplies. Used by {@code CampaignServiceImpl} to back the
 * search/filter/pagination REST API without a proliferation of derived
 * repository query methods for every combination of filters — the same
 * approach used by the Event Management module's
 * {@code com.ngo.event.util.EventSpecifications}.
 */
public final class CampaignSpecifications {

    private CampaignSpecifications() {
    }

    public static Specification<Campaign> build(String keyword,
                                                  CampaignStatus campaignStatus,
                                                  String campaignCategory,
                                                  LocalDate startDateFrom,
                                                  LocalDate startDateTo) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            predicates.add(criteriaBuilder.isFalse(root.get("deleted")));

            if (keyword != null && !keyword.isBlank()) {
                String likePattern = "%" + keyword.toLowerCase() + "%";
                predicates.add(criteriaBuilder.or(
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("campaignName")), likePattern),
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("campaignCode")), likePattern),
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("organizerName")), likePattern)
                ));
            }

            if (campaignStatus != null) {
                predicates.add(criteriaBuilder.equal(root.get("campaignStatus"), campaignStatus));
            }

            if (campaignCategory != null && !campaignCategory.isBlank()) {
                predicates.add(criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("campaignCategory")), campaignCategory.toLowerCase()));
            }

            if (startDateFrom != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("startDate"), startDateFrom));
            }

            if (startDateTo != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("startDate"), startDateTo));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
