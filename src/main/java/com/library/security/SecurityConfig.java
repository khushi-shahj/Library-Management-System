package com.library.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                        "/login",
                        "/css/**")
                .permitAll()

                .requestMatchers(
                        "/books-ui/delete/**",
                        "/members-ui/delete/**")
                .hasRole("ADMIN")

                .requestMatchers(
                        "/dashboard-ui",
                        "/books-ui/**",
                        "/members-ui/**",
                        "/issues-ui/**")
                .hasAnyRole(
                        "ADMIN",
                        "STAFF")

                .anyRequest()
                .authenticated())

            .formLogin(form -> form

                .loginPage("/login")
                .defaultSuccessUrl(
                        "/dashboard-ui",
                        true)
                .permitAll())

            .logout(logout -> logout

                .logoutSuccessUrl("/login")
                .permitAll());

        return http.build();
    }
}