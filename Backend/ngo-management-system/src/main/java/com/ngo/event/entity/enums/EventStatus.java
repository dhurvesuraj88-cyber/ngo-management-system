package com.ngo.event.entity.enums;

/**
 * Lifecycle status of an NGO event, from initial planning through
 * completion or cancellation. Drives dashboard classification
 * (upcoming / completed / cancelled) and governs which operations
 * (e.g. registration, invitation) are permitted at a given point in
 * the event's lifecycle.
 */
public enum EventStatus {
    DRAFT,
    SCHEDULED,
    ONGOING,
    COMPLETED,
    CANCELLED,
    POSTPONED
}
