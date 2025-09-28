package com.kalakriti.sharedlibrary.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record NotificationRequest(
        @NotBlank(message = "Recipient email is required")
        @Email(message = "Invalid recipient email")
        String to,
        @NotBlank(message = "Subject is required")
        String subject,
        @NotBlank(message = "Body is required")
        String body
) {
}
