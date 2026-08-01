package com.ngo.compliance.controller;

import com.ngo.compliance.common.ApiResponse;
import com.ngo.compliance.dto.AnnualReportMasterDto;
import com.ngo.compliance.service.AnnualReportMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/annual-reports")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")public class AnnualReportMasterController {

    private final AnnualReportMasterService service;

    @PostMapping
    public ApiResponse<AnnualReportMasterDto> create(@Valid @RequestBody AnnualReportMasterDto dto) {
        return ApiResponse.success("Annual report created", service.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<AnnualReportMasterDto> update(@PathVariable Long id, @Valid @RequestBody AnnualReportMasterDto dto) {
        return ApiResponse.success("Annual report updated", service.update(id, dto));
    }

    @GetMapping("/{id}")
    public ApiResponse<AnnualReportMasterDto> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @GetMapping
    public ApiResponse<List<AnnualReportMasterDto>> getAll() {
        return ApiResponse.success(service.getAll());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
