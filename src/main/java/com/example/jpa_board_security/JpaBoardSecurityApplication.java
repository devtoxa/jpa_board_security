package com.example.jpa_board_security;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class JpaBoardSecurityApplication {
    public static void main(String[] args) {
        SpringApplication.run(JpaBoardSecurityApplication.class, args);
    }
}
