package com.project.logBookApp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SpringSecurity  {

    @Bean
    public SecurityFilterChain securityConfig(HttpSecurity http) throws Exception{
    http.authorizeHttpRequests(auth -> auth
            .anyRequest().authenticated()
            .anyRequest().permitAll()
            );
    return http.build();
    }
}
