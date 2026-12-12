package com.example.carbooking.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.carbooking.common.error.ConflictException;
import com.example.carbooking.common.error.NotFoundException;
import com.example.carbooking.common.error.UnauthorizedException;
import com.example.carbooking.security.JwtService;
import com.example.carbooking.users.User;
import com.example.carbooking.users.UserFactory;
import com.example.carbooking.users.UserRepository;
import com.example.carbooking.users.UserResponse;

@Service
public class AuthService {

    private final UserRepository users;
    private final UserFactory userFactory;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository users,
            UserFactory userFactory,
            PasswordEncoder passwordEncoder,
            JwtService jwtService
    ) {
        this.users = users;
        this.userFactory = userFactory;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {

        String email = normalize(request.email());

        if (users.existsByEmail(email)) {
            throw new ConflictException("email already exists");
        }

        User user = userFactory.create(
                request,
                email,
                passwordEncoder.encode(request.password())
        );

        return issueToken(users.save(user));
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {

        User user = users.findByEmail(normalize(request.email()))
                .filter(u -> passwordEncoder.matches(
                        request.password(),
                        u.getPasswordHash()
                ))
                .orElseThrow(() ->
                        new UnauthorizedException("invalid email or password")
                );

        return issueToken(user);
    }

    @Transactional(readOnly = true)
    public UserResponse me(Long userId) {

        return users.findById(userId)
                .map(UserResponse::from)
                .orElseThrow(() -> new NotFoundException("user"));
    }

    private AuthResponse issueToken(User user) {

        JwtService.Token token = jwtService.generate(user);

        return new AuthResponse(
                token.value(),
            "Bearer",
                UserResponse.from(user)
        );
    }

    private static String normalize(String email) {
        return email.trim().toLowerCase();
    }
}