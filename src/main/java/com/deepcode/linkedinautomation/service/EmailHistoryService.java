
package com.deepcode.linkedinautomation.service;

import com.deepcode.linkedinautomation.entity.EmailHistory;
import com.deepcode.linkedinautomation.repository.EmailHistoryRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmailHistoryService {

    private final EmailHistoryRepository emailHistoryRepository;

    public EmailHistoryService(
            EmailHistoryRepository emailHistoryRepository) {
        this.emailHistoryRepository = emailHistoryRepository;
    }

    public List<EmailHistory> getAllHistory() {
        return emailHistoryRepository.findAll();
    }

    public List<EmailHistory> getHistoryByStatus(String status) {
        return emailHistoryRepository.findByStatus(status);
    }

    public List<EmailHistory> getHistoryByRecipient(String email) {
        return emailHistoryRepository
                .findByRecipientEmailContainingIgnoreCase(email);
    }

    public List<EmailHistory> getHistoryByDateRange(
            LocalDateTime start,
            LocalDateTime end) {

        if (start.isAfter(end)) {
            throw new IllegalArgumentException(
                    "Start date must be before or equal to end date"
            );
        }

        return emailHistoryRepository
                .findByAttemptedAtBetween(start, end);
    }

    public Page<EmailHistory> getPaginatedHistory(
            int page,
            int size,
            String sortBy,
            String direction) {

        if (page < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page number cannot be negative"
            );
        }

        if (size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Page size must be between 1 and 100"
            );
        }

        List<String> allowedFields = List.of(
                "id",
                "draftId",
                "recipientEmail",
                "subject",
                "status",
                "attemptedAt"
        );

        if (!allowedFields.contains(sortBy)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid sorting field"
            );
        }

        if (!direction.equalsIgnoreCase("asc")
                && !direction.equalsIgnoreCase("desc")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Direction must be asc or desc"
            );
        }

        Sort sort = direction.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        return emailHistoryRepository.findAll(pageable);
    }

    public Page<EmailHistory> getHistoryByStatusPaged(
            String status, Pageable pageable) {
        return emailHistoryRepository.findByStatus(status, pageable);
    }

    public Page<EmailHistory> getHistoryByRecipientPaged(
            String email, Pageable pageable) {
        return emailHistoryRepository
                .findByRecipientEmailContainingIgnoreCase(email, pageable);
    }

    public Page<EmailHistory> getHistoryByDateRangePaged(
            LocalDateTime start,
            LocalDateTime end,
            Pageable pageable) {

        if (start.isAfter(end)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Start date must be before or equal to end date"
            );
        }

        return emailHistoryRepository
                .findByAttemptedAtBetween(start, end, pageable);
    }
}
