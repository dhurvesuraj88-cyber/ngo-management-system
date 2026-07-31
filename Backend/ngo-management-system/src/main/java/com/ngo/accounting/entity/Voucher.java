package com.ngo.accounting.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.ngo.accounting.enums.VoucherStatus;
import com.ngo.accounting.enums.VoucherType;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "account_vouchers_master",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_voucher_no", columnNames = "voucher_number")
    },
    indexes = {
        @Index(name = "idx_voucher_type", columnList = "voucher_type"),
        @Index(name = "idx_voucher_date", columnList = "voucher_date"),
        @Index(name = "idx_voucher_status", columnList = "status")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Voucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "voucher_id")
    private Long voucherId;

    @NotBlank(message = "Voucher number is required")
    @Column(name = "voucher_number", nullable = false, length = 50)
    private String voucherNumber;

    @NotNull(message = "Voucher type is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "voucher_type", nullable = false, length = 30)
    private VoucherType voucherType;

    @NotNull(message = "Voucher date is required")
    @Column(name = "voucher_date", nullable = false)
    private LocalDate voucherDate;

    @Column(name = "reference_no", length = 100)
    private String referenceNo;

    @NotBlank(message = "Narration is required")
    @Column(name = "narration", nullable = false, columnDefinition = "TEXT")
    private String narration;

    @NotNull(message = "Total amount is required")
    @Column(name = "total_amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal totalAmount;

    @NotNull(message = "Voucher status is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private VoucherStatus status;

    @Column(name = "created_by", length = 100)
    private String createdBy;

    @Column(name = "created_date", nullable = false, updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "updated_date", nullable = false)
    private LocalDateTime updatedDate;

    @Builder.Default
    @OneToMany(
        mappedBy = "voucher",
        cascade = CascadeType.ALL,
        orphanRemoval = true,
        fetch = FetchType.EAGER
    )
    @JsonManagedReference
    private List<VoucherItem> items = new ArrayList<>();

    @PrePersist
    public void onCreate() {
        this.createdDate = LocalDateTime.now();
        this.updatedDate = LocalDateTime.now();
        if (this.status == null) this.status = VoucherStatus.POSTED;
        if (this.voucherDate == null) this.voucherDate = LocalDate.now();
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedDate = LocalDateTime.now();
    }
}
