package com.sari.enterprise_user_service.dto;

public record UserResponse(
        Long id,
        String username,
        String email
) {
}
