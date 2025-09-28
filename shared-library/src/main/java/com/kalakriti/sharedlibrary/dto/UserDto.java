package com.kalakriti.sharedlibrary.dto;

import java.time.LocalDateTime;

import com.kalakriti.sharedlibrary.enums.UserType;

public record UserDto(
        Long id,
        String username,
        String email,
        UserType userType,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
