package com.ngo.accounting.entity;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.ngo.accounting.enums.EntryType;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(
    name = "account_voucher_items_master",
    indexes = {
        @Index(name = "idx_vitem_voucher", columnList = "voucher_id"),
        @Index(name = "idx_vitem_account", columnList = "chart_of_account_id")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VoucherItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "item_id")
    private Long itemId;

    @NotNull(message = "Voucher reference is required")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voucher_id", nullable = false)
    @JsonBackReference
    private Voucher voucher;

    @NotNull(message = "Chart of account reference is required")
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "chart_of_account_id", nullable = false)
    private ChartOfAccount chartOfAccount;

    @Column(name = "account_name", length = 150)
    private String accountName;

    @NotNull(message = "Entry type (DEBIT/CREDIT) is required")
    @Enumerated(EnumType.STRING)
    @Column(name = "entry_type", nullable = false, length = 10)
    private EntryType entryType;

    @NotNull(message = "Amount is required")
    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(name = "particulars", length = 255)
    private String particulars;
}
