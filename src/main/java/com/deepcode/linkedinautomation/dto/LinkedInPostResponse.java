package com.deepcode.linkedinautomation.dto;

import java.time.LocalDateTime;

public record LinkedInPostResponse(
        Long id,
        String content,
        String location,
        String postUrl,
        LocalDateTime postedAt,
        String keyword,
        String processingStatus
) {
}