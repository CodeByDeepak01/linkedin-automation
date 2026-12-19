
package com.deepcode.linkedinautomation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "email_history",
        indexes = {
                @Index(name = "idx_email_history_status_attempted_at",
                        columnList = "status, attempted_at"),
                @Index(name = "idx_email_history_recipient_email",
                        columnList = "recipient_email")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long draftId;

    private String recipientEmail;

    private String subject;

    private String status;

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    private LocalDateTime attemptedAt;
}
