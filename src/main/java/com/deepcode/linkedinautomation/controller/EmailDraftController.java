
package com.deepcode.linkedinautomation.controller;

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
    public EmailDraft createDraft(@PathVariable Long recruiterId) {
        return emailDraftService.createDraft(recruiterId);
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
    public EmailDraft approveDraft(@PathVariable Long draftId) {

        return emailDraftService.approveDraft(draftId);
    }


    @PostMapping("/send/{draftId}")
    public EmailDraft sendApprovedDraft(@PathVariable Long draftId) {

        return emailDraftService.sendApprovedDraft(draftId);
    }


}
