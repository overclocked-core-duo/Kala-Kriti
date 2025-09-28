package com.kalakriti.sharedlibrary.dto;

import java.time.Instant;

public record JwtResponse(
        String token,
        String tokenType,
        Instant expiresAt
) {
    public static JwtResponse ofBearer(String token, Instant expiresAt) {
        return new JwtResponse(token, "Bearer", expiresAt);
    }
}
