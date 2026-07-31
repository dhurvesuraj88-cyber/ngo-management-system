package com.ngo.donation.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.ngo.donation.dto.request.DonationSearchRequest;
import com.ngo.donation.entity.Donation;

import jakarta.persistence.criteria.Predicate;

/**
 * Builds a {@link Specification} for {@link Donation} out of a
 * {@link DonationSearchRequest} — every populated field on the request
 * becomes one AND-ed predicate; unset fields are simply skipped.
 */
public final class DonationSpecification {

    private DonationSpecification() {
    }

    public static Specification<Donation> build(Long ngoId, DonationSearchRequest request) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            predicates.add(cb.equal(root.get("ngo").get("id"), ngoId));
            predicates.add(cb.isFalse(root.get("deleted")));

            if (request.getDonationNumber() != null && !request.getDonationNumber().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("donationNumber")),
                        "%" + request.getDonationNumber().toLowerCase() + "%"));
            }

            if (request.getDonorName() != null && !request.getDonorName().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("donorName")),
                        "%" + request.getDonorName().toLowerCase() + "%"));
            }

            if (request.getPhone() != null && !request.getPhone().isBlank()) {
                predicates.add(cb.like(root.get("phone"), "%" + request.getPhone() + "%"));
            }

            if (request.getEmail() != null && !request.getEmail().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("email")),
                        "%" + request.getEmail().toLowerCase() + "%"));
            }

            if (request.getPanNumber() != null && !request.getPanNumber().isBlank()) {
                predicates.add(cb.equal(cb.upper(root.get("panNumber")), request.getPanNumber().toUpperCase()));
            }

            if (request.getCampaign() != null && !request.getCampaign().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("campaign")),
                        "%" + request.getCampaign().toLowerCase() + "%"));
            }

            if (request.getProject() != null && !request.getProject().isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("project")),
                        "%" + request.getProject().toLowerCase() + "%"));
            }

            if (request.getStatus() != null) {
                predicates.add(cb.equal(root.get("status"), request.getStatus()));
            }

            if (request.getMode() != null) {
                predicates.add(cb.equal(root.get("mode"), request.getMode()));
            }

            if (request.getDonationType() != null) {
                predicates.add(cb.equal(root.get("donationType"), request.getDonationType()));
            }

            if (request.getCategory() != null) {
                predicates.add(cb.equal(root.get("category"), request.getCategory()));
            }

            if (request.getDateFrom() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("donationDate"), request.getDateFrom()));
            }

            if (request.getDateTo() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("donationDate"), request.getDateTo()));
            }

            if (request.getAmountMin() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("amount"), request.getAmountMin()));
            }

            if (request.getAmountMax() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("amount"), request.getAmountMax()));
            }

            if (request.getRecurring() != null) {
                predicates.add(request.getRecurring()
                        ? cb.isNotNull(root.get("recurringSchedule"))
                        : cb.isNull(root.get("recurringSchedule")));
            }

            if (request.getAnonymous() != null) {
                predicates.add(cb.equal(root.get("anonymous"), request.getAnonymous()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
