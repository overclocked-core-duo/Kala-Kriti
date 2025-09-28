package com.kalakriti.sharedlibrary.dto;

public record OrderItemDto(
        Long id,
        Long artworkId,
        Integer quantity,
        Double price
) {
}
