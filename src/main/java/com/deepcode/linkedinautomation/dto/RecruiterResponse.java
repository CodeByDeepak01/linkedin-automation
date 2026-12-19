package com.deepcode.linkedinautomation.dto;

import java.time.LocalDateTime;

public record RecruiterResponse(
        Long id,
        String recruiterName,
        String companyName,
        String email,
        String postUrl,
        LocalDateTime extractedAt
) {
}