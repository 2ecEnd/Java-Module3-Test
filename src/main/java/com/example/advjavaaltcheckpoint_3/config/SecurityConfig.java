package com.example.advjavaaltcheckpoint_3.config;

import com.example.advjavaaltcheckpoint_3.dto.ApiResponse;
import com.example.advjavaaltcheckpoint_3.dto.ErrorMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import tools.jackson.databind.ObjectMapper;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    private final ObjectMapper objectMapper;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session  ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                ).authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/employee").hasRole("ADMIN")
                        .anyRequest().permitAll()
                ).httpBasic(Customizer.withDefaults())
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((
                                request,
                                 response,
                                 authException
                                ) -> {
                                    response.setContentType("application/json");
                                    response.setStatus(HttpStatus.UNAUTHORIZED.value());
                                    String json = objectMapper.writeValueAsString(
                                            ApiResponse.failure(new ErrorMessage(
                                                    "UNAUTHORIZED",
                                                    "Требуется аутентификация"
                                            ))
                                    );
                                    response.getWriter().write(json);
                                }
                        ).accessDeniedHandler((
                                request,
                                 response,
                                 accessDeniedException
                                ) -> {
                                    response.setContentType("application/json");
                                    response.setStatus(HttpStatus.FORBIDDEN.value());
                                    String json = objectMapper.writeValueAsString(
                                            ApiResponse.failure(new ErrorMessage(
                                                    "FORBIDDEN",
                                                    "Доступ запрещён"
                                            ))
                                    );
                                    response.getWriter().write(json);
                                }
                        )
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}