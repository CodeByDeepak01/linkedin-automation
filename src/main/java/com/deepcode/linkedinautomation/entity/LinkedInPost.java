
package com.deepcode.linkedinautomation.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "linkedin_posts",
        indexes = {
                @Index(name = "idx_linkedin_posts_processing_status",
                        columnList = "processing_status"),
                @Index(name = "idx_linkedin_posts_posted_at",
                        columnList = "posted_at")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LinkedInPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Post content cannot be empty")
    @Size(max = 10000, message = "Post content cannot exceed 10000 characters")
    @Column(columnDefinition = "TEXT")
    private String content;

    @NotBlank(message = "Location cannot be empty")
    private String location;

    private String postUrl;

    @NotNull(message = "Posted date cannot be empty")
    private LocalDateTime postedAt;

    @Size(max = 100, message = "Keyword cannot exceed 100 characters")
    private String keyword;

    @Column(length = 20)
    private String processingStatus;

    private LocalDateTime processingUpdatedAt;

}
