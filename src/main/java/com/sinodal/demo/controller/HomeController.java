package com.sinodal.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class HomeController {
    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    @GetMapping("/")
    public String home() {
        try {
            logger.debug("Acessando endpoint raiz da API");
            return "=== Checkers Game API is running! ===\n" +
                    "Endpoints disponíveis:\n" +
                    "/api/games\n" +
                    "/api/boards\n" +
                    "/api/pieces\n" +
                    "/api/players\n" +
                    "/api/moves";
        } catch (Exception e) {
            logger.error("Erro ao acessar home: {}", e.getMessage());
            throw e;
        }
    }
}
