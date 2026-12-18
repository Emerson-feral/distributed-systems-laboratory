package com.distributedsystems.security_spring_boot_starter.config;

import org.springframework.security.config.Customizer;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                return http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth
                                .requestMatchers(HttpMethod.POST, "/user").permitAll()
                                .requestMatchers("/user/**").hasAnyRole("user", "admin")
                                .requestMatchers(HttpMethod.POST, "/game").hasRole("admin")
                                .requestMatchers(HttpMethod.GET, "/game", "/game/**").hasAnyRole("user", "admin")
                                .requestMatchers("/error").permitAll()
                                .anyRequest()
                                .authenticated())
                                .oauth2ResourceServer(oauth -> oauth.jwt(
                                                jwt -> jwt.jwtAuthenticationConverter(
                                                                jwtAuthenticationConverter())))
                                .build();
        }

        public JwtAuthenticationConverter jwtAuthenticationConverter() {
                JwtAuthenticationConverter converter = new JwtAuthenticationConverter();

                converter.setJwtGrantedAuthoritiesConverter(jwt -> {
                        Map<String, Object> realmAccess = jwt.getClaim("realm_access");

                        if (realmAccess == null) {
                                return java.util.Collections.emptyList();
                        }

                        Collection<String> roles = (Collection<String>) realmAccess.get("roles");

                        if (roles == null) {
                                return java.util.Collections.emptyList();
                        }

                        return roles.stream()
                                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                                        .collect(Collectors.toList());
                });

                return converter;
        }

}
