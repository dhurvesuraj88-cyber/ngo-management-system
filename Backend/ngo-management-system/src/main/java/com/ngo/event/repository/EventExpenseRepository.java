package com.ngo.event.repository;

import com.ngo.event.entity.EventExpense;
import com.ngo.event.entity.enums.ExpenseCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface EventExpenseRepository extends JpaRepository<EventExpense, Long> {

    Optional<EventExpense> findByIdAndDeletedFalse(Long id);

    Optional<EventExpense> findByEventIdAndIdAndDeletedFalse(Long eventId, Long expenseId);

    List<EventExpense> findByEventIdAndDeletedFalse(Long eventId);

    Page<EventExpense> findByEventIdAndDeletedFalse(Long eventId, Pageable pageable);

    Page<EventExpense> findByEventIdAndExpenseCategoryAndDeletedFalse(
            Long eventId, ExpenseCategory expenseCategory, Pageable pageable);

    @Query("select coalesce(sum(e.amount), 0) from EventExpense e where e.event.id = :eventId and e.deleted = false")
    BigDecimal sumAmountByEventId(@Param("eventId") Long eventId);

    @Query("select coalesce(sum(e.amount), 0) from EventExpense e where e.deleted = false")
    BigDecimal sumAmount();

    @Query("select e.expenseCategory as category, coalesce(sum(e.amount), 0) as total "
            + "from EventExpense e where e.deleted = false group by e.expenseCategory")
    List<Object[]> sumAmountGroupedByCategory();
}
