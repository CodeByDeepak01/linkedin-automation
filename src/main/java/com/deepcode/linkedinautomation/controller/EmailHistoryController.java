
package com.deepcode.linkedinautomation.controller;

import com.deepcode.linkedinautomation.dto.ApiResponse;
import com.deepcode.linkedinautomation.entity.EmailHistory;
import com.deepcode.linkedinautomation.service.EmailHistoryService;

import com.deepcode.linkedinautomation.util.PaginationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/email-history")
public class EmailHistoryController {

    private final EmailHistoryService emailHistoryService;

    public EmailHistoryController(
            EmailHistoryService emailHistoryService) {
        this.emailHistoryService = emailHistoryService;
    }

    @GetMapping
    public ApiResponse<List<EmailHistory>> getAllHistory() {

        List<EmailHistory> history = emailHistoryService.getAllHistory();

        return ApiResponse.success(
                "Email history fetched successfully",
                history
        );
    }

    @GetMapping("/status")
    public List<EmailHistory> getHistoryByStatus(
            @RequestParam String status) {

        return emailHistoryService.getHistoryByStatus(status);
    }

    @GetMapping("/recipient")
    public List<EmailHistory> getHistoryByRecipient(
            @RequestParam String email) {

        return emailHistoryService.getHistoryByRecipient(email);
    }

    @GetMapping("/date-range")
    public List<EmailHistory> getHistoryByDateRange(
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end) {

        return emailHistoryService.getHistoryByDateRange(start, end);
    }

    @GetMapping("/paged")
    public Page<EmailHistory> getPaginatedHistory(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "attemptedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Pageable pageable = PaginationUtil.createPageable(
                page, size, sortBy, direction
        );

        return emailHistoryService.getPaginatedHistory(
                page, size, sortBy, direction
        );
    }

    @GetMapping("/status/paged")
    public Page<EmailHistory> getStatusPaged(
            @RequestParam String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "attemptedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Pageable pageable = PaginationUtil.createPageable(
                page, size, sortBy, direction
        );

        return emailHistoryService.getHistoryByStatusPaged(
                status, pageable
        );
    }

    @GetMapping("/recipient/paged")
    public Page<EmailHistory> getRecipientPaged(
            @RequestParam String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "attemptedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Pageable pageable = PaginationUtil.createPageable(
                page, size, sortBy, direction
        );

        return emailHistoryService.getHistoryByRecipientPaged(
                email, pageable
        );
    }

    @GetMapping("/date-range/paged")
    public Page<EmailHistory> getDateRangePaged(
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "attemptedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction) {

        Pageable pageable = PaginationUtil.createPageable(
                page, size, sortBy, direction
        );

        return emailHistoryService.getHistoryByDateRangePaged(
                start, end, pageable
        );
    }
}
