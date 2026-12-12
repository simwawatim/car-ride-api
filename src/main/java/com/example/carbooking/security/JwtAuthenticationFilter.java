
package com.example.carbooking.security;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import jakarta.servlet.ServletException;
import jakarta.servlet.FilterChain;
import java.io.IOException;
import java.util.List;


public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final String PREFIX = "Bearer ";

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain
    ) throws ServletException, IOException {

        String header = request.getHeader(HttpHeaders.AUTHORIZATION);

        if (header != null && header.startsWith(PREFIX)) {

            jwtService.parse(header.substring(PREFIX.length()))
                    .ifPresent(user -> {

                        List<SimpleGrantedAuthority> authorities =
                                List.of(new SimpleGrantedAuthority(
                                        "ROLE_" + user.role().name()
                                ));

                        SecurityContext context =
                                SecurityContextHolder.createEmptyContext();

                        context.setAuthentication(
                                new UsernamePasswordAuthenticationToken(
                                        user,
                                        null,
                                        authorities
                                )
                        );

                        SecurityContextHolder.setContext(context);
                    });
        }

        chain.doFilter(request, response);
    }
}
