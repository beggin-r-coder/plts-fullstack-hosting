package com.tcs.plts.controller;

import com.tcs.plts.common.enums.Role;
import com.tcs.plts.dto.ApiResponse;
import com.tcs.plts.dto.StakeholderDto;
import com.tcs.plts.service.StakeholderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Tag(name = "Stakeholders", description = "Stakeholder management endpoints for manufacturers, QA, packaging, and retailers")
public class StakeholderController {

    private final StakeholderService stakeholderService;

    @PostMapping("/organizations/{orgId}/stakeholders")
    @Operation(summary = "Create Stakeholder", description = "Create a new stakeholder (Manufacturer, QA, Packaging, or Retailer) for an organization")
    public ResponseEntity<ApiResponse<StakeholderDto.Response>> createStakeholder(
            @PathVariable Long orgId,
            @Valid @RequestBody StakeholderDto.CreateRequest request) {
        StakeholderDto.Response response = stakeholderService.createStakeholder(orgId, request);
        return ResponseEntity.ok(ApiResponse.success("Stakeholder created successfully", response));
    }

    @GetMapping("/organizations/{orgId}/stakeholders")
    @Operation(summary = "Get Organization Stakeholders", description = "Retrieve all stakeholders for an organization, optionally filtered by role")
    public ResponseEntity<ApiResponse<List<StakeholderDto.Response>>> getStakeholders(
            @PathVariable Long orgId,
            @RequestParam(required = false) Role role) {
        List<StakeholderDto.Response> list = stakeholderService.getStakeholdersByOrg(orgId, role);
        return ResponseEntity.ok(ApiResponse.success("Stakeholders retrieved successfully", list));
    }

    @GetMapping("/stakeholders/{id}")
    @Operation(summary = "Get Stakeholder by ID", description = "Retrieve stakeholder details by ID")
    public ResponseEntity<ApiResponse<StakeholderDto.Response>> getStakeholderById(@PathVariable Long id) {
        StakeholderDto.Response response = stakeholderService.getStakeholderById(id);
        return ResponseEntity.ok(ApiResponse.success("Stakeholder detail", response));
    }
}
