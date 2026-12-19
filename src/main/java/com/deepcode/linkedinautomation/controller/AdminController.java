package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.dto.ApiResponse;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/dashboard")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<String> getAdminDashboard() {

        return ApiResponse.success(
                "Admin access granted",
                "Welcome to the Admin Dashboard"
        );
    }
}