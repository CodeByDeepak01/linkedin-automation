
package com.deepcode.linkedinautomation.repository;

import com.deepcode.linkedinautomation.entity.EmailHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EmailHistoryRepository
        extends JpaRepository<EmailHistory, Long> {

    List<EmailHistory> findByStatus(String status);

    List<EmailHistory> findByRecipientEmailContainingIgnoreCase(
            String recipientEmail
    );

    List<EmailHistory> findByAttemptedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    Page<EmailHistory> findByStatus(
            String status,
            Pageable pageable
    );

    Page<EmailHistory> findByRecipientEmailContainingIgnoreCase(
            String email,
            Pageable pageable
    );

    Page<EmailHistory> findByAttemptedAtBetween(
            LocalDateTime start,
            LocalDateTime end,
            Pageable pageable
    );
}
