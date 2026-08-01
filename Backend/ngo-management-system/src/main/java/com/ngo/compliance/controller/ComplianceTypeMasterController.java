package com.ngo.compliance.controller;

import com.ngo.compliance.common.ApiResponse;
import com.ngo.compliance.dto.ComplianceTypeMasterDto;
import com.ngo.compliance.service.ComplianceTypeMasterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliance-types")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ComplianceTypeMasterController {

    private final ComplianceTypeMasterService service;

    @PostMapping
    public ApiResponse<ComplianceTypeMasterDto> create(@Valid @RequestBody ComplianceTypeMasterDto dto) {
        return ApiResponse.success("Compliance type created", service.create(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<ComplianceTypeMasterDto> update(@PathVariable Long id, @Valid @RequestBody ComplianceTypeMasterDto dto) {
        return ApiResponse.success("Compliance type updated", service.update(id, dto));
    }

    @GetMapping("/{id}")
    public ApiResponse<ComplianceTypeMasterDto> getById(@PathVariable Long id) {
        return ApiResponse.success(service.getById(id));
    }

    @GetMapping
    public ApiResponse<List<ComplianceTypeMasterDto>> getAll() {
        return ApiResponse.success(service.getAll());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
