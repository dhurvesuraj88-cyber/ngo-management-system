package com.ngo.donation.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ngo.donation.entity.DonationRecurringSchedule;
import com.ngo.donation.entity.enums.RecurringStatus;

@Repository
public interface DonationRecurringScheduleRepository
        extends JpaRepository<DonationRecurringSchedule, Long> {

    List<DonationRecurringSchedule> findByNgoIdAndDeletedFalse(Long ngoId);

    Optional<DonationRecurringSchedule> findByNgoIdAndIdAndDeletedFalse(Long ngoId, Long scheduleId);

    /**
     * Schedules due to generate a new donation today or earlier —
     * used by the scheduled job that runs the recurring donation cycle.
     */
    List<DonationRecurringSchedule> findByStatusAndNextDueDateLessThanEqualAndDeletedFalse(
            RecurringStatus status, LocalDate date);
}
