package com.ngo.management.controller;

import com.ngo.management.model.EventRecord;
import com.ngo.management.repository.EventRecordRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/events")
@CrossOrigin(origins = "*")
public class EventRecordController {

    private final EventRecordRepository eventRepo;

    public EventRecordController(EventRecordRepository eventRepo) {
        this.eventRepo = eventRepo;
    }

    @GetMapping
    public List<EventRecord> getAllEvents(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status) {
        return eventRepo.findAll().stream()
                .filter(e -> search == null || search.trim().isEmpty() ||
                        (e.getTitle() != null && e.getTitle().toLowerCase().contains(search.toLowerCase())) ||
                        (e.getEventType() != null && e.getEventType().toLowerCase().contains(search.toLowerCase())) ||
                        (e.getLocation() != null && e.getLocation().toLowerCase().contains(search.toLowerCase())) ||
                        (e.getOrganizer() != null && e.getOrganizer().toLowerCase().contains(search.toLowerCase())))
                .filter(e -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (e.getStatus() != null && e.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventRecord> getEventById(@PathVariable Long id) {
        return eventRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public EventRecord createEvent(@RequestBody EventRecord event) {
        if (event.getEventDate() == null) event.setEventDate(LocalDate.now());
        if (event.getStatus() == null) event.setStatus("Planning");
        if (event.getInvitationCount() == null) event.setInvitationCount(100);
        if (event.getRegisteredCount() == null) event.setRegisteredCount(50);
        if (event.getAttendedCount() == null) event.setAttendedCount(45);
        if (event.getAttendancePercentage() == null && event.getRegisteredCount() != null && event.getRegisteredCount() > 0) {
            event.setAttendancePercentage((int) Math.min(100, Math.round(((double) event.getAttendedCount() / event.getRegisteredCount()) * 100)));
        }
        if (event.getInvitationLink() == null && event.getTitle() != null) {
            String safeTitle = event.getTitle().replaceAll("[^a-zA-Z0-9]", "_").toLowerCase();
            event.setInvitationLink("https://sanwaad.org/invites/event_" + safeTitle + ".pdf");
        }
        if (event.getFeedbackRating() == null) event.setFeedbackRating("Good");
        return eventRepo.save(event);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventRecord> updateEvent(@PathVariable Long id, @RequestBody EventRecord updated) {
        return eventRepo.findById(id).map(e -> {
            e.setTitle(updated.getTitle());
            e.setEventType(updated.getEventType());
            e.setEventDate(updated.getEventDate());
            e.setLocation(updated.getLocation());
            e.setOrganizer(updated.getOrganizer());
            e.setStatus(updated.getStatus());
            e.setInvitationCount(updated.getInvitationCount());
            e.setInvitationLink(updated.getInvitationLink());
            e.setInvitationStatus(updated.getInvitationStatus());
            e.setRegisteredCount(updated.getRegisteredCount());
            e.setMaxCapacity(updated.getMaxCapacity());
            e.setRegistrationFee(updated.getRegistrationFee());
            e.setAttendedCount(updated.getAttendedCount());
            e.setAttendancePercentage(updated.getAttendancePercentage());
            e.setFeedbackRating(updated.getFeedbackRating());
            e.setFeedbackSummary(updated.getFeedbackSummary());
            e.setAllocatedBudget(updated.getAllocatedBudget());
            e.setActualExpense(updated.getActualExpense());
            e.setExpenseCategory(updated.getExpenseCategory());
            return ResponseEntity.ok(eventRepo.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        if (eventRepo.existsById(id)) {
            eventRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
