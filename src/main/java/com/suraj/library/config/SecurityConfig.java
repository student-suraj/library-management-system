package com.suraj.library.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

        private final JwtAuthenticationFilter jwtAuthenticationFilter;

        public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
                this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        }

        @Bean
        SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

                http
                                .csrf(csrf -> csrf.disable())

                                .formLogin(form -> form.disable())

                                .httpBasic(httpBasic -> httpBasic.disable())

                                .sessionManagement(session -> session
                                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                                .authorizeHttpRequests(auth -> auth

                                                // Public Pages
                                                .requestMatchers(
                                                                "/",
                                                                "/dashboard",
                                                                "/books-page",
                                                                "/add-book",
                                                                "/edit-book/**",
                                                                "/update-book/**",
                                                                "/save-book",
                                                                "/delete-book/**",
                                                                "/reservations",
                                                                "/fines",
                                                                "/pay-fine/**",
                                                                "/delete-fine/**",
                                                                "/contact",
                                                                "/admin-dashboard",
                                                                "/login-page",
                                                                "/register-page",
                                                                "/css/**",
                                                                "/js/**",
                                                                "/images/**",
                                                                "/webjars/**",
                                                                "/issue-book",
                                                                "/issued-books",
                                                                "/reservations",
                                                                "/return-book/**")
                                                .permitAll()
                                                // Authentication APIs
                                                .requestMatchers(
                                                                "/api/auth/**",
                                                                "/swagger-ui/**",
                                                                "/swagger-ui.html",
                                                                "/v3/api-docs/**")
                                                .permitAll()

                                                // User APIs
                                                .requestMatchers(
                                                                "/api/books/browse/**",
                                                                "/api/books/search/**",
                                                                "/api/contact/**",
                                                                "/api/issues/**",
                                                                "/api/reservations/**")
                                                .hasAnyRole("USER", "ADMIN")

                                                // Admin APIs
                                                .requestMatchers("/api/admin/**")
                                                .hasRole("ADMIN")

                                                .anyRequest()
                                                .authenticated())

                                .addFilterBefore(
                                                jwtAuthenticationFilter,
                                                UsernamePasswordAuthenticationFilter.class);

                return http.build();
        }

        @Bean
        AuthenticationManager authenticationManager(
                        AuthenticationConfiguration configuration) throws Exception {

                return configuration.getAuthenticationManager();
        }
}