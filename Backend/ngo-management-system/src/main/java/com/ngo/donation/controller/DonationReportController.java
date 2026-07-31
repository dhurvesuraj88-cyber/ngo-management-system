package com.ngo.donation.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ngo.donation.dto.request.DonationReportRequest;
import com.ngo.donation.dto.response.DonationReportResponse;
import com.ngo.donation.entity.enums.ExportFormat;
import com.ngo.donation.service.DonationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ngos/{ngoId}/donations/reports")
@RequiredArgsConstructor
@Validated
public class DonationReportController {

    private final DonationService donationService;

    @GetMapping
    public ResponseEntity<DonationReportResponse> generateReport(
            @PathVariable Long ngoId,
            @Valid DonationReportRequest request) {

        return ResponseEntity.ok(donationService.generateReport(ngoId, request));
    }

    @GetMapping("/export")
    public ResponseEntity<byte[]> exportReport(
            @PathVariable Long ngoId,
            @Valid DonationReportRequest request,
            @RequestParam ExportFormat format) {

        byte[] content = donationService.exportReport(ngoId, request, format);

        String extension = switch (format) {
            case EXCEL -> "xlsx";
            case CSV -> "csv";
            case PDF -> "pdf";
        };

        MediaType mediaType = switch (format) {
            case EXCEL -> MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            case CSV -> MediaType.parseMediaType("text/csv");
            case PDF -> MediaType.APPLICATION_PDF;
        };

        String fileName = "donation-report-" + request.getReportType().name().toLowerCase() + "." + extension;

        return ResponseEntity.ok()
                .contentType(mediaType)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"")
                .body(content);
    }
}
