package com.deepcode.linkedinautomation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record LinkedInPostRequest(

        @NotBlank(message = "Post content cannot be empty")
        @Size(max = 10000, message = "Post content cannot exceed 10000 characters")
        String content,

        @NotBlank(message = "Location cannot be empty")
        String location,

        String postUrl,

        @NotNull(message = "Posted date cannot be empty")
        LocalDateTime postedAt,

        @Size(max = 100, message = "Keyword cannot exceed 100 characters")
        String keyword

) {
}