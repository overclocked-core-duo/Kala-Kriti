package com.kalakriti.sharedlibrary.dto;

import java.time.LocalDateTime;
import java.util.List;

public record OrderDto(
        Long id,
        Long userId,
        LocalDateTime orderDate,
        String status,
        Double totalAmount,
        List<OrderItemDto> items
) {
}
