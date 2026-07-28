package com.ngo.event.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ngo.event.entity.enums.ExpenseCategory;
import com.ngo.event.entity.enums.PaymentMode;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * A single expense incurred for an {@link Event}. Owning ("many") side
 * of a many-to-one relationship back to {@code Event} via the
 * {@code event_id} foreign key on {@code event_expense}.
 */
@Getter
@Setter
@ToString(exclude = "event")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "event_expense",
        indexes = {
                @Index(name = "idx_expense_event", columnList = "event_id"),
                @Index(name = "idx_expense_category", columnList = "expense_category")
        })
public class EventExpense extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "expense_category", nullable = false, length = 30)
    private ExpenseCategory expenseCategory;

    @Column(name = "expense_title", nullable = false, length = 255)
    private String expenseTitle;

    @Column(name = "vendor_name", length = 255)
    private String vendorName;

    @Column(name = "invoice_number", length = 100)
    private String invoiceNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_mode", nullable = false, length = 20)
    private PaymentMode paymentMode;

    @Column(name = "amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(name = "expense_date", nullable = false)
    private LocalDate expenseDate;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;
}
