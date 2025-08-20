package com.example.service.impl;

import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.dto.UserDto;
import com.example.entity.ApiResponse;
import com.example.entity.User;
import com.example.enums.Role;
import com.example.exception.UserAlreadyExistException;
import com.example.exception.UserNotFoundException;
import com.example.jwt.CustomUserDetails;
import com.example.jwt.JwtUtil;
import com.example.repository.UserRepository;
import com.example.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final ModelMapper modelMapper;


    @Override
    public ApiResponse<String> registerUser(RegisterRequest registerRequest) {
        // Check if username or email already exists
        if (userRepository
                .findByUsername(registerRequest.getUsername())
                .isPresent() || userRepository
                .findByEmail(registerRequest.getEmail())
                .isPresent()) {
            throw new UserAlreadyExistException("User already exists");
        }

        // Map RegisterRequest → User
        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setRole(Role.ROLE_USER);

        User savedUser = userRepository.save(user);

        CustomUserDetails userDetails = new CustomUserDetails(savedUser);
        String token = jwtUtil.generateToken(userDetails);

        return new ApiResponse<>(token, "User registered successfully", true);
    }

    @Override
    public ApiResponse<String> loginUser(LoginRequest loginRequest) {
        User user = userRepository
                .findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new UserNotFoundException("Invalid email or password");
        }

        CustomUserDetails userDetails = new CustomUserDetails(user);
        String token = jwtUtil.generateToken(userDetails);

        return new ApiResponse<>(token, "Login successful", true);
    }

    @Override
    public UserDto getCurrentUserProfile(Principal principal) {
        if (principal == null) {
            throw new RuntimeException("User not authenticated");
        }

        User user = userRepository
                .findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found: " + principal.getName()));

        return modelMapper.map(user, UserDto.class);
    }
}