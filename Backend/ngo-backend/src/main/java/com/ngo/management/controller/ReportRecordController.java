package com.ngo.management.controller;

import com.ngo.management.model.ReportRecord;
import com.ngo.management.repository.ReportRecordRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "*")
public class ReportRecordController {

    private final ReportRecordRepository reportRepo;

    public ReportRecordController(ReportRecordRepository reportRepo) {
        this.reportRepo = reportRepo;
    }

    @GetMapping
    public List<ReportRecord> getAllReports(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String reportType,
            @RequestParam(required = false) String status) {
        return reportRepo.findAll().stream()
                .filter(r -> search == null || search.trim().isEmpty() ||
                        (r.getReportTitle() != null && r.getReportTitle().toLowerCase().contains(search.toLowerCase())) ||
                        (r.getReportType() != null && r.getReportType().toLowerCase().contains(search.toLowerCase())) ||
                        (r.getSummaryNotes() != null && r.getSummaryNotes().toLowerCase().contains(search.toLowerCase())))
                .filter(r -> reportType == null || reportType.trim().isEmpty() || "All".equalsIgnoreCase(reportType) || (r.getReportType() != null && r.getReportType().equalsIgnoreCase(reportType)))
                .filter(r -> status == null || status.trim().isEmpty() || "All".equalsIgnoreCase(status) || (r.getStatus() != null && r.getStatus().equalsIgnoreCase(status)))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReportRecord> getReportById(@PathVariable Long id) {
        return reportRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ReportRecord createReport(@RequestBody ReportRecord report) {
        if (report.getGeneratedDate() == null) report.setGeneratedDate(LocalDate.now());
        if (report.getFiscalYear() == null) report.setFiscalYear("FY 2025-26");
        if (report.getStatus() == null) report.setStatus("Published");
        if (report.getFileFormat() == null) report.setFileFormat("PDF");
        if (report.getFileSize() == null) report.setFileSize("1.5 MB");
        if (report.getReportUrl() == null && report.getReportTitle() != null) {
            String safeTitle = report.getReportTitle().replaceAll("[^a-zA-Z0-9]", "_").toLowerCase();
            report.setReportUrl("https://sanwaad.org/reports/statutory_" + safeTitle + ".pdf");
        }
        return reportRepo.save(report);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReportRecord> updateReport(@PathVariable Long id, @RequestBody ReportRecord updated) {
        return reportRepo.findById(id).map(r -> {
            r.setReportTitle(updated.getReportTitle());
            r.setReportType(updated.getReportType());
            r.setFiscalYear(updated.getFiscalYear());
            r.setGeneratedDate(updated.getGeneratedDate());
            r.setGeneratedBy(updated.getGeneratedBy());
            r.setFileFormat(updated.getFileFormat());
            r.setFileSize(updated.getFileSize());
            r.setReportUrl(updated.getReportUrl());
            r.setSummaryNotes(updated.getSummaryNotes());
            r.setStatus(updated.getStatus());
            return ResponseEntity.ok(reportRepo.save(r));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        if (reportRepo.existsById(id)) {
            reportRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
