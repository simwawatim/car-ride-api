package com.example.carbooking.auth;

import com.example.carbooking.users.UserResponse;

public record AuthResponse(
        String accessToken,
        String tokenType,
        UserResponse user
) {}