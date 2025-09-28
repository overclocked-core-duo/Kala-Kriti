package com.kalakriti.sharedlibrary.dto;

public record LoginResponse(
        UserDto user,
        JwtResponse jwt
) {
}
