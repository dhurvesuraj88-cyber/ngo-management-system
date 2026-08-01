package com.ngo.event.util;

import com.ngo.event.entity.Event;
import com.ngo.event.entity.enums.EventStatus;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Builds a dynamic {@link Specification} for filtering and searching
 * {@link Event} records, combining whichever optional criteria the
 * caller supplies. Used by {@code EventServiceImpl} to back the
 * search/filter/pagination REST API without a proliferation of
 * derived repository query methods for every combination of filters.
 */
public final class EventSpecifications {

    private EventSpecifications() {
    }

    public static Specification<Event> build(String keyword,
                                              EventStatus eventStatus,
                                              String eventCategory,
                                              String city,
                                              LocalDate startDateFrom,
                                              LocalDate startDateTo) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            predicates.add(criteriaBuilder.isFalse(root.get("deleted")));

            if (keyword != null && !keyword.isBlank()) {
                String likePattern = "%" + keyword.toLowerCase() + "%";
                predicates.add(criteriaBuilder.or(
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("eventName")), likePattern),
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("eventCode")), likePattern),
                        criteriaBuilder.like(criteriaBuilder.lower(root.get("organizerName")), likePattern)
                ));
            }

            if (eventStatus != null) {
                predicates.add(criteriaBuilder.equal(root.get("eventStatus"), eventStatus));
            }

            if (eventCategory != null && !eventCategory.isBlank()) {
                predicates.add(criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("eventCategory")), eventCategory.toLowerCase()));
            }

            if (city != null && !city.isBlank()) {
                predicates.add(criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("city")), city.toLowerCase()));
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
