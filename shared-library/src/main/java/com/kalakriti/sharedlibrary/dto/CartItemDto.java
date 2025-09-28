package com.kalakriti.sharedlibrary.dto;

import java.time.LocalDateTime;

public record CartItemDto(
        Long id,
        Long userId,
        Long artworkId,
        Integer quantity,
        LocalDateTime createdAt
) {
}
