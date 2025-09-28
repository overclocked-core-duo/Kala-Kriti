package com.kalakriti.sharedlibrary.dto;

public record ApiResponse(
        boolean success,
        String message
) {
    public static ApiResponse success(String message) {
        return new ApiResponse(true, message);
    }

    public static ApiResponse failure(String message) {
        return new ApiResponse(false, message);
    }
}
