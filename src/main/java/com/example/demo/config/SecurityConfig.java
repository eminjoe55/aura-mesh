// src/main/java/com/example/demo/config/SecurityConfig.java
package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(authz -> authz
                .requestMatchers("/login", "/register", "/css/**", "/js/**").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            // --- UPDATED LOGOUT CONFIGURATION ---
            .logout(logout -> logout
                // Specifies the URL to trigger logout. This is the default, but it's good to be explicit.
                .logoutUrl("/logout")
                // Redirects to the login page with a "logout" parameter after a successful logout.
                .logoutSuccessUrl("/login?logout")
                // Invalidates the HTTP session, effectively logging the user out on the server side.
                .invalidateHttpSession(true)
                // Deletes the session cookie ("JSESSIONID") from the browser, ensuring the user is not remembered.
                .deleteCookies("JSESSIONID")
                .permitAll()
            );
        return http.build();
    }
}