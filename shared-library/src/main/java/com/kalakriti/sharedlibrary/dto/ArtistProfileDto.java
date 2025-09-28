package com.kalakriti.sharedlibrary.dto;

import java.time.LocalDateTime;

public record ArtistProfileDto(
        Long id,
        String bio,
        String profileImageUrl,
        String contactInformation,
        String socialMediaLinks,
        Long userId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
