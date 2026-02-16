package com.sari.enterprise_user_service.dto;

public record CreateUserRequest(
        String username,
        String email,
        String password
) {
}
