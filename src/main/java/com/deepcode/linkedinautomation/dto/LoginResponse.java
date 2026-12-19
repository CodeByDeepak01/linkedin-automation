package com.deepcode.linkedinautomation.dto;

public record LoginResponse(
        String accessToken,
        String tokenType
) {
}