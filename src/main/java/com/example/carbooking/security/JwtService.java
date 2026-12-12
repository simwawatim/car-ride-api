package com.example.carbooking.security;

import org.springframework.stereotype.Service;
import com.example.carbooking.users.Role;
import com.example.carbooking.users.User;
import java.nio.charset.StandardCharsets;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.JwtException;
import javax.crypto.SecretKey;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;

@Service
public class JwtService {

    public record Token(String value, Instant expiresAt) {

    }

    private final SecretKey key;
    private final Duration ttl;

    public JwtService(JwtProperties properties) {
        if (properties.secret() == null || properties.secret().isBlank() || properties.secret().length() < 32) {
            throw new IllegalArgumentException(
                    "JWT secret must not be null or blank and must be at least 32 characters long");
        }
        this.key = Keys.hmacShaKeyFor(properties.secret().getBytes(StandardCharsets.UTF_8));
        this.ttl = properties.ttl();
    }

    public Token generate(User user) {
        Instant now = Instant.now();
        Instant expiresAt = now.plus(ttl);

        String value = Jwts.builder()
                .subject(user.getId().toString())
                .claim("role", user.getRole().name())
                .issuedAt(java.util.Date.from(now))
                .expiration(java.util.Date.from(expiresAt))
                .signWith(key)
                .compact();

        return new Token(value, expiresAt);
    }

    public Optional<AuthenticatedUser> parse(String token) {
        try {
            Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
            String role = claims.get("role", String.class);
            if (role == null) {
                return Optional.empty();
            }
            return Optional.of(new AuthenticatedUser(Long.parseLong(claims.getSubject()), Role.valueOf(role)));
        } catch (JwtException | IllegalArgumentException e) {
            return Optional.empty();
        }
    }

}
