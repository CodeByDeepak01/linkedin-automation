package com.deepcode.linkedinautomation.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "Name cannot be empty")
        @Size(max = 100, message = "Name is too long")
        String name,

        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Enter a valid email")
        @Size(max = 254)
        String email,

        @NotBlank(message = "Password cannot be empty")
        @Size(min = 8, max = 72,
                message = "Password must be between 8 and 72 characters")
        String password

) {
}