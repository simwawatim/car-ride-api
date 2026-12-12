
package com.example.carbooking.security;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpMethod;
import java.io.IOException;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtService jwtService
    ) throws Exception {

        http
            .csrf(AbstractHttpConfigurer::disable)
            .httpBasic(AbstractHttpConfigurer::disable)
            .formLogin(AbstractHttpConfigurer::disable)

            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )

            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                    "/healthz",
                    "/error",
                    "/api/auth/register",
                    "/api/auth/login"
                ).permitAll()

                .requestMatchers(
                    "/swagger-ui.html",
                    "/swagger-ui/**",
                    "/v3/api-docs/**"
                ).permitAll()

                .requestMatchers("/api/drivers/**")
                .hasRole("DRIVER")

                .requestMatchers(HttpMethod.POST, "/api/rides")
                .hasRole("PASSENGER")

                .requestMatchers(HttpMethod.POST, "/api/rides/*/cancel")
                .hasRole("PASSENGER")
                .requestMatchers(HttpMethod.GET, "/api/rides/available")
                .hasRole("DRIVER")

                .requestMatchers(
                    HttpMethod.POST,
                    "/api/rides/*/accept",
                    "/api/rides/*/start",
                    "/api/rides/*/complete"
                ).hasRole("DRIVER")

                .anyRequest().authenticated()
            )
            .exceptionHandling(exception -> exception

                .authenticationEntryPoint((req, res, ex) ->
                    writeError(res, 401, "missing or invalid token")
                )

                .accessDeniedHandler((req, res, ex) ->
                    writeError(res, 403, "your role is not allowed to do this")
                )
            )

            .addFilterBefore(
                new JwtAuthenticationFilter(jwtService),
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    private static void writeError(
            HttpServletResponse response,
            int status,
            String message
    ) throws IOException {

        response.setStatus(status);
        response.setContentType("application/json");
        response.getWriter().write("{\"error\":\"" + message + "\"}");
    }
}
