
package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.dto.ApiResponse;
import com.deepcode.linkedinautomation.entity.EmailDraft;
import com.deepcode.linkedinautomation.service.EmailDraftService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/email-drafts")
public class EmailDraftController {

    private final EmailDraftService emailDraftService;

    public EmailDraftController(EmailDraftService emailDraftService) {
        this.emailDraftService = emailDraftService;
    }

    @PostMapping("/create/{recruiterId}")
    public ApiResponse<EmailDraft> createDraft(
            @PathVariable Long recruiterId) {

        EmailDraft draft = emailDraftService.createDraft(recruiterId);

        return ApiResponse.success(
                "Email draft created successfully",
                draft
        );
    }

    @GetMapping
    public List<EmailDraft> getAllDrafts() {
        return emailDraftService.getAllDrafts();
    }


    @GetMapping("/{draftId}")
    public EmailDraft getDraftById(@PathVariable Long draftId) {

        return emailDraftService.getAllDrafts()
                .stream()
                .filter(draft -> draft.getId().equals(draftId))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Email draft not found"
                ));
    }

    @PutMapping("/approve/{draftId}")
    public ApiResponse<EmailDraft> approveDraft(
            @PathVariable Long draftId) {

        EmailDraft draft = emailDraftService.approveDraft(draftId);

        return ApiResponse.success(
                "Email draft approved successfully",
                draft
        );
    }

    @PostMapping("/send/{draftId}")
    public ApiResponse<EmailDraft> sendDraft(
            @PathVariable Long draftId) {

        EmailDraft draft = emailDraftService.sendApprovedDraft(draftId);

        return ApiResponse.success(
                "Email draft processed successfully",
                draft
        );
    }

    @PostMapping("/create/{recruiterId}/template/{templateId}")
    public ApiResponse<EmailDraft> createDraftFromTemplate(
            @PathVariable Long recruiterId,
            @PathVariable Long templateId) {

        return ApiResponse.success(
                "Email draft created from template",
                emailDraftService.createDraft(recruiterId, templateId)
        );
    }
}
