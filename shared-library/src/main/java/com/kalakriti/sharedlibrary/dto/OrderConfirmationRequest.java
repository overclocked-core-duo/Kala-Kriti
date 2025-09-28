package com.kalakriti.sharedlibrary.dto;

import java.util.List;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record OrderConfirmationRequest(
        @NotBlank(message = "Recipient email is required")
        @Email(message = "Invalid recipient email")
        String to,
        @NotBlank(message = "Order identifier is required")
        String orderNumber,
        @NotEmpty(message = "Order items cannot be empty")
        List<String> items,
        double totalAmount
) {
}
