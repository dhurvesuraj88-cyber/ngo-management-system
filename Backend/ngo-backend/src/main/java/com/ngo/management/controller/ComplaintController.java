package com.ngo.management.controller;

import com.ngo.management.model.ComplaintRecord;
import com.ngo.management.repository.ComplaintRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class ComplaintController {

    private final ComplaintRepository complaintRepo;

    public ComplaintController(ComplaintRepository complaintRepo) {
        this.complaintRepo = complaintRepo;
    }

    @GetMapping
    public List<ComplaintRecord> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String recordType,
            @RequestParam(required = false) String status) {
        List<ComplaintRecord> list = complaintRepo.findAll();
        return list.stream()
                .filter(c -> recordType == null || recordType.equalsIgnoreCase("All") || c.getRecordType().equalsIgnoreCase(recordType))
                .filter(c -> status == null || status.equalsIgnoreCase("All") || c.getStatus().equalsIgnoreCase(status))
                .filter(c -> search == null || search.isBlank() ||
                        c.getSubject().toLowerCase().contains(search.toLowerCase()) ||
                        c.getComplainantName().toLowerCase().contains(search.toLowerCase()) ||
                        (c.getTicketNumber() != null && c.getTicketNumber().toLowerCase().contains(search.toLowerCase())))
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ComplaintRecord> getById(@PathVariable Long id) {
        return complaintRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ComplaintRecord create(@RequestBody ComplaintRecord complaint) {
        if (complaint.getLogDate() == null) {
            complaint.setLogDate(LocalDate.now());
        }
        if (complaint.getTicketNumber() == null || complaint.getTicketNumber().isBlank()) {
            complaint.setTicketNumber("TKT-" + System.currentTimeMillis() % 100000);
        }
        if (complaint.getStatus() == null) {
            complaint.setStatus("Pending");
        }
        return complaintRepo.save(complaint);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ComplaintRecord> update(@PathVariable Long id, @RequestBody ComplaintRecord details) {
        return complaintRepo.findById(id).map(c -> {
            c.setTicketNumber(details.getTicketNumber());
            c.setRecordType(details.getRecordType());
            c.setComplainantName(details.getComplainantName());
            c.setContactEmail(details.getContactEmail());
            c.setContactPhone(details.getContactPhone());
            c.setCategory(details.getCategory());
            c.setPriority(details.getPriority());
            c.setSubject(details.getSubject());
            c.setDescription(details.getDescription());
            c.setLogDate(details.getLogDate() != null ? details.getLogDate() : c.getLogDate());
            c.setAssignedTo(details.getAssignedTo());
            c.setResolutionNotes(details.getResolutionNotes());
            c.setResolutionDate(details.getResolutionDate());
            c.setTurnaroundDays(details.getTurnaroundDays());
            c.setSatisfactionRating(details.getSatisfactionRating());
            c.setStatus(details.getStatus());
            return ResponseEntity.ok(complaintRepo.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        complaintRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
