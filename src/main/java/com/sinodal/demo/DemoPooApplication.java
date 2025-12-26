package com.sinodal.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoPooApplication {
    public static void main(String[] args) {
        SpringApplication.run(DemoPooApplication.class, args);
        System.out.println("=== Checkers Game API Started ===");
        System.out.println("API disponível em: http://localhost:8080");
        System.out.println("Endpoints: /api/games, /api/boards, /api/pieces, /api/players, /api/moves");
    }
}
