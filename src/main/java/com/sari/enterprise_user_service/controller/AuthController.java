package com.sari.enterprise_user_service.controller;

import com.sari.enterprise_user_service.dto.LoginRequest;
import com.sari.enterprise_user_service.dto.LoginResponse;
import com.sari.enterprise_user_service.service.CustomUserDetailsService;
import com.sari.enterprise_user_service.util.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final CustomUserDetailsService userService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid  @RequestBody LoginRequest loginRequest)
    {
        return ResponseEntity.ok(new ApiResponse<>(true,"Login Successfully",userService.login(loginRequest)));
    }
}
