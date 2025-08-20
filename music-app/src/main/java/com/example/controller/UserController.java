package com.example.controller;

import com.example.dto.UserDto;
import com.example.entity.ApiResponse;
import com.example.service.AuthService;
import com.example.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController

@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final AuthService authService;

    @GetMapping("/current-user")
    public ResponseEntity<?> getCurrentUser(Principal principal) {
        try {
            UserDto userDto = authService.getCurrentUserProfile(principal);
            return ResponseEntity.ok(new ApiResponse<>(userDto, "User profile retrieved successfully", true));
        }
        catch (Exception e) {
            return ResponseEntity
                    .badRequest()
                    .body(new ApiResponse<>(null, "Failed to retrieve user profile: " + e.getMessage(), false));
        }
    }
}
