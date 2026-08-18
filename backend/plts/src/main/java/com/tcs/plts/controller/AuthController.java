package com.tcs.plts.controller;

import com.tcs.plts.dto.ApiResponse;
import com.tcs.plts.dto.AuthRequests;
import com.tcs.plts.dto.AuthResponse;
import com.tcs.plts.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication and authorization endpoints for organizations and stakeholders")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register-org")
    @Operation(summary = "Register Organization", description = "Register a new organization and send verification OTP")
    public ResponseEntity<ApiResponse<Void>> registerOrg(@Valid @RequestBody AuthRequests.OrgRegisterRequest request) {
        authService.registerOrganization(request);
        return ResponseEntity.ok(ApiResponse.success("Organization registered successfully. Verification OTP sent to email."));
    }

    @PostMapping("/verify-org-otp")
    @Operation(summary = "Verify Organization OTP", description = "Verify OTP and complete organization registration")
    public ResponseEntity<ApiResponse<AuthResponse>> verifyOrgOtp(@Valid @RequestBody AuthRequests.VerifyOtpRequest request) {
        AuthResponse response = authService.verifyOrgOtp(request);
        return ResponseEntity.ok(ApiResponse.success("Organization email verified successfully", response));
    }

    @PostMapping("/login-org")
    @Operation(summary = "Organization Login Request", description = "Request OTP for organization login")
    public ResponseEntity<ApiResponse<Void>> loginOrg(@Valid @RequestBody AuthRequests.OrgLoginRequest request) {
        authService.sendOrgLoginOtp(request);
        return ResponseEntity.ok(ApiResponse.success("Login OTP sent to your registered email."));
    }

    @PostMapping("/verify-org-login-otp")
    @Operation(summary = "Verify Organization Login OTP", description = "Verify OTP and complete organization login")
    public ResponseEntity<ApiResponse<AuthResponse>> verifyOrgLoginOtp(@Valid @RequestBody AuthRequests.VerifyOtpRequest request) {
        AuthResponse response = authService.verifyOrgLoginOtp(request);
        return ResponseEntity.ok(ApiResponse.success("Organization login successful", response));
    }

    @PostMapping("/send-stakeholder-otp")
    @Operation(summary = "Stakeholder Login Request", description = "Request OTP for stakeholder login using generated user ID")
    public ResponseEntity<ApiResponse<Void>> sendStakeholderOtp(@Valid @RequestBody AuthRequests.StakeholderLoginRequest request) {
        authService.sendStakeholderOtp(request);
        return ResponseEntity.ok(ApiResponse.success("OTP sent to registered stakeholder email."));
    }

    @PostMapping("/verify-stakeholder-otp")
    @Operation(summary = "Verify Stakeholder OTP", description = "Verify OTP and complete stakeholder login")
    public ResponseEntity<ApiResponse<AuthResponse>> verifyStakeholderOtp(@Valid @RequestBody AuthRequests.VerifyOtpRequest request) {
        AuthResponse response = authService.verifyStakeholderOtp(request);
        return ResponseEntity.ok(ApiResponse.success("Stakeholder login successful", response));
    }
}
