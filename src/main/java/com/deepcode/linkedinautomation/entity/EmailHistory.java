
package com.deepcode.linkedinautomation.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_history")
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
