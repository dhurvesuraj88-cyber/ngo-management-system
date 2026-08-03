package com.ngo.management.controller;

import com.ngo.management.model.FinanceRecord;
import com.ngo.management.repository.FinanceRecordRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/finance")
@CrossOrigin(origins = "*")
public class FinanceController {

    private final FinanceRecordRepository financeRepo;

    public FinanceController(FinanceRecordRepository financeRepo) {
        this.financeRepo = financeRepo;
    }

    @GetMapping
    public List<FinanceRecord> getAllRecords(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status) {
        return financeRepo.findAll().stream()
                .filter(f -> search == null || search.trim().isEmpty() ||
                        (f.getVoucherNo() != null && f.getVoucherNo().toLowerCase().contains(search.toLowerCase())) ||
                        (f.getDescription() != null && f.getDescription().toLowerCase().contains(search.toLowerCase())) ||
                        (f.getCategory() != null && f.getCategory().toLowerCase().contains(search.toLowerCase())))
                .filter(f -> type == null || type.trim().isEmpty() || "All".equalsIgnoreCase(type) || (f.getType() != null && f.getType().equalsIgnoreCase(type)))
                .filter(f -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (f.getStatus() != null && f.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @PostMapping
    public FinanceRecord createRecord(@RequestBody FinanceRecord record) {
        if (record.getVoucherNo() == null) {
            record.setVoucherNo("VOUCH-" + (1000 + financeRepo.count() + 1));
        }
        if (record.getTransactionDate() == null) record.setTransactionDate(LocalDate.now());
        if (record.getStatus() == null) record.setStatus("Approved");
        return financeRepo.save(record);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FinanceRecord> updateRecord(@PathVariable Long id, @RequestBody FinanceRecord updated) {
        return financeRepo.findById(id).map(f -> {
            f.setVoucherNo(updated.getVoucherNo());
            f.setType(updated.getType());
            f.setCategory(updated.getCategory());
            f.setAmount(updated.getAmount());
            f.setTransactionDate(updated.getTransactionDate());
            f.setDescription(updated.getDescription());
            f.setPaymentMethod(updated.getPaymentMethod());
            f.setStatus(updated.getStatus());
            return ResponseEntity.ok(financeRepo.save(f));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
        if (financeRepo.existsById(id)) {
            financeRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
