package com.kalakriti.sharedlibrary.dto;

import java.time.LocalDateTime;

public record ArtworkDto(
        Long id,
        String title,
        String description,
        Double price,
        String imageUrl,
        Long artistId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
