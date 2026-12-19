
package com.deepcode.linkedinautomation.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "email_drafts",
        indexes = {
                @Index(name = "idx_email_drafts_status",
                        columnList = "status")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailDraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recipientEmail;

    @NotBlank(message = "Email subject cannot be empty")
    @Size(max = 200, message = "Subject cannot exceed 200 characters")
    private String subject;

    @NotBlank(message = "Email body cannot be empty")
    @Column(columnDefinition = "TEXT")
    private String body;

    private String status;

    private LocalDateTime createdAt;
}