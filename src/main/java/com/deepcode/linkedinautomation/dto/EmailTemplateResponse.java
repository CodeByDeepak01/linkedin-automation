package com.deepcode.linkedinautomation.dto;

import java.time.LocalDateTime;

public record EmailTemplateResponse(
        Long id,
        String name,
        String subject,
        String body,
        boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}