package com.ngo.donation.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.ngo.donation.service.DonationService;

import lombok.RequiredArgsConstructor;

/**
 * Runs the recurring donation cycle once a day: any {@code ACTIVE}
 * {@code DonationRecurringSchedule} whose {@code nextDueDate} has
 * arrived gets a new {@code Donation} generated for it. Requires
 * {@code @EnableScheduling} on the application class (already added).
 *
 * <p>The same cycle can also be triggered on demand via
 * {@code POST /api/donations/recurring/process-due}
 * ({@code RecurringDonationAdminController}).</p>
 */
@Component
@RequiredArgsConstructor
public class RecurringDonationScheduler {

    private static final Logger log = LoggerFactory.getLogger(RecurringDonationScheduler.class);

    private final DonationService donationService;

    /**
     * Runs daily at 01:00 server time — late enough that "today's"
     * donations from a schedule due today are generated before staff
     * start their day, early enough to be done well before business
     * hours in most deployments.
     */
    @Scheduled(cron = "0 0 1 * * *")
    public void runRecurringDonationCycle() {

        int generatedCount = donationService.processDueRecurringSchedules();

        log.info("Recurring donation cycle complete: {} donation(s) generated.", generatedCount);
    }
}
