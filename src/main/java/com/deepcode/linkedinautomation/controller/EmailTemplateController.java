package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.dto.ApiResponse;
import com.deepcode.linkedinautomation.dto.EmailTemplateRequest;
import com.deepcode.linkedinautomation.dto.EmailTemplateResponse;
import com.deepcode.linkedinautomation.service.EmailTemplateService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/email-templates")
public class EmailTemplateController {

    private final EmailTemplateService templateService;

    public EmailTemplateController(EmailTemplateService templateService) {
        this.templateService = templateService;
    }

    @PostMapping
    public ApiResponse<EmailTemplateResponse> createTemplate(
            @Valid @RequestBody EmailTemplateRequest request) {

        return ApiResponse.success(
                "Email template created successfully",
                templateService.createTemplate(request)
        );
    }

    @GetMapping
    public ApiResponse<List<EmailTemplateResponse>> getAllTemplates() {

        return ApiResponse.success(
                "Email templates fetched successfully",
                templateService.getAllTemplates()
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<EmailTemplateResponse> getTemplate(
            @PathVariable Long id) {

        return ApiResponse.success(
                "Email template fetched successfully",
                templateService.getTemplate(id)
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<EmailTemplateResponse> updateTemplate(
            @PathVariable Long id,
            @Valid @RequestBody EmailTemplateRequest request) {

        return ApiResponse.success(
                "Email template updated successfully",
                templateService.updateTemplate(id, request)
        );
    }
}