package com.yuno.PaymentOrchestrationSystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            // Disable CSRF only for H2 console
            .csrf(csrf -> csrf
                    .ignoringRequestMatchers("/h2-console/**")
            )

            // Allow iframe for H2 console
            .headers(headers -> headers
                    .frameOptions(frame -> frame.disable())
            )

            .authorizeHttpRequests(auth -> auth
                    // Allow H2 console without login
                    .requestMatchers("/h2-console/**").permitAll()

                    // Secure APIs
                    .requestMatchers("/api/**").authenticated()

                    .anyRequest().authenticated()
            )

            // Enable login form
            .formLogin(Customizer.withDefaults())

            // Also allow Postman (Basic Auth)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}