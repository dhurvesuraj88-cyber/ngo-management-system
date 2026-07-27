package com.ngo.profile.entity.enums;

/**
 * Generic active/inactive lifecycle status, shared by sub-records
 * (bank accounts, branches) whose status does not need the richer
 * compliance-oriented states modeled by {@link NgoStatus}.
 */
public enum RecordStatus {
    ACTIVE,
    INACTIVE
}
