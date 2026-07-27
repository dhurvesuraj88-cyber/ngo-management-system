package com.ngo.profile.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.profile.entity.enums.AccountType;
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
 * A bank account maintained by an NGO. An NGO may hold multiple bank
 * accounts, so this is the owning ("many") side of a many-to-one
 * relationship back to {@link Ngo} via the {@code ngo_id} foreign key
 * on {@code ngo_bank_account}.
 */
@Getter
@Setter
@ToString(exclude = "ngo")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "ngo_bank_account")
public class NgoBankAccount extends BaseEntity {

    @Column(name = "bank_name", nullable = false, length = 255)
    private String bankName;

    @Column(name = "branch_name", nullable = false, length = 255)
    private String branchName;

    @Column(name = "ifsc", nullable = false, length = 11)
    private String ifsc;

    @Column(name = "account_number", nullable = false, unique = true, length = 30)
    private String accountNumber;

    @Column(name = "account_holder", nullable = false, length = 255)
    private String accountHolder;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 20)
    private AccountType accountType;

    /**
     * Marks this as the NGO's primary operating account. Enforcing
     * that only one account per NGO can be primary is a business rule
     * enforced in the service layer, not at the entity/schema level.
     */
    @Column(name = "primary_account", nullable = false)
    @Builder.Default
    private boolean primaryAccount = false;

    /**
     * Storage path/URL of the scanned cancelled cheque.
     */
    @Column(name = "cancelled_cheque", length = 500)
    private String cancelledCheque;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    @Builder.Default
    private RecordStatus status = RecordStatus.ACTIVE;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ngo_id", nullable = false)
    private Ngo ngo;
}
