package com.ngo.profile.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.profile.entity.enums.BranchType;
import com.ngo.profile.entity.enums.RecordStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * A branch/office location operated by an NGO. An NGO may operate
 * multiple branches, so this is the owning ("many") side of a
 * many-to-one relationship back to {@link Ngo} via the {@code ngo_id}
 * foreign key on {@code ngo_branch}.
 */
@Getter
@Setter
@ToString(exclude = "ngo")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ngo_branch")
public class NgoBranch extends BaseEntity {

    @Column(name = "branch_name", nullable = false, length = 255)
    private String branchName;

    @Column(name = "branch_code", nullable = false, unique = true, length = 50)
    private String branchCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "branch_type", nullable = false, length = 30)
    private BranchType branchType;

    @Column(name = "address", nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(name = "state", nullable = false, length = 100)
    private String state;

    @Column(name = "district", length = 100)
    private String district;

    @Column(name = "city", nullable = false, length = 100)
    private String city;

    @Column(name = "pincode", nullable = false, length = 10)
    private String pincode;

    @Column(name = "contact_person", length = 255)
    private String contactPerson;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "phone", length = 15)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private RecordStatus status = RecordStatus.ACTIVE;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false)
    private Ngo ngo;
}
