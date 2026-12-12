package com.example.carbooking.security;

import com.example.carbooking.users.Role;

public record AuthenticatedUser(Long id, Role role) {
    
    
}
