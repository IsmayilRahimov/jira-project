package org.example.jiraproject.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {
    @Bean

    public PasswordEncoder passwordEncoder() {  // bu metod bize sifreni DB-da hashleyir ve gizli qalmasini saglayir:
        return new BCryptPasswordEncoder();
    }
}
