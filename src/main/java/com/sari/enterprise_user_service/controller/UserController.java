package com.sari.enterprise_user_service.controller;

import com.sari.enterprise_user_service.dto.CreateUserRequest;
import com.sari.enterprise_user_service.dto.UserResponse;
import com.sari.enterprise_user_service.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final CustomUserDetailsService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody CreateUserRequest createUserRequest)
    {
        return ResponseEntity.ok( userService.createUser(createUserRequest));
    }

    @GetMapping("/test")
    public String test(){
        return "JWT Working";
    }
}

