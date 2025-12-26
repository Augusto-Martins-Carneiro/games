package com.sinodal.demo.controller;

import com.sinodal.demo.factory.GameFactory;
import com.sinodal.demo.model.Game;
import com.sinodal.demo.repositories.GameRepository;
import com.sinodal.demo.singleton.GameManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private static final Logger logger = LoggerFactory.getLogger(GameController.class);

    @Autowired
    private GameRepository gameRepository;

    @GetMapping
    public List<Game> getAllGames() {
        try {
            logger.debug("Iniciando busca de todos os jogos");
            System.out.println("[API] GET /api/games - Listando todos os jogos");
            List<Game> games = gameRepository.findAll();
            logger.debug("Retornando {} jogos", games.size());
            return games;
        } catch (Exception e) {
            logger.error("Erro ao buscar jogos: {}", e.getMessage());
            throw e;
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Game> getGameById(@PathVariable Long id) {
        try {
            logger.debug("Buscando jogo com ID: {}", id);
            System.out.println("[API] GET /api/games/" + id);
            return gameRepository.findById(id)
                    .map(game -> {
                        logger.debug("Jogo encontrado: {}", id);
                        return ResponseEntity.ok(game);
                    })
                    .orElseGet(() -> {
                        logger.debug("Jogo não encontrado: {}", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao buscar jogo {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @PostMapping
    public Game createGame(@RequestBody(required = false) Game game) {
        try {
            logger.debug("=== USANDO PADRÃO FACTORY E SINGLETON ===");
            System.out.println("[API] POST /api/games - APLICANDO FACTORY + SINGLETON");

            // PADRÃO FACTORY - Cria o objeto Game de forma encapsulada
            Game newGame = GameFactory.createQuickGame();
            System.out.println("[CONTROLLER] Jogo criado via FACTORY");

            // PADRÃO SINGLETON - Registra o jogo na instância única do GameManager
            GameManager.getInstance().registerGame(newGame);
            System.out.println("[CONTROLLER] Jogo registrado via SINGLETON");

            Game savedGame = gameRepository.save(newGame);
            logger.debug("Jogo criado com ID: {} usando Factory e Singleton", savedGame.getId());
            return savedGame;
        } catch (Exception e) {
            logger.error("Erro ao criar jogo: {}", e.getMessage());
            throw e;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Game> updateGame(@PathVariable Long id, @RequestBody Game gameDetails) {
        try {
            logger.debug("Atualizando jogo ID: {}", id);
            System.out.println("[API] PUT /api/games/" + id);
            return gameRepository.findById(id)
                    .map(game -> {
                        game.setCurrentTurn(gameDetails.getCurrentTurn());
                        game.setFinished(gameDetails.isFinished());
                        Game updated = gameRepository.save(game);
                        logger.debug("Jogo {} atualizado com sucesso", id);
                        return ResponseEntity.ok(updated);
                    })
                    .orElseGet(() -> {
                        logger.debug("Jogo {} não encontrado para atualização", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao atualizar jogo {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
        try {
            logger.debug("Deletando jogo ID: {}", id);
            System.out.println("[API] DELETE /api/games/" + id);
            return gameRepository.findById(id)
                    .map(game -> {
                        gameRepository.delete(game);
                        logger.debug("Jogo {} deletado com sucesso", id);
                        return ResponseEntity.ok().<Void>build();
                    })
                    .orElseGet(() -> {
                        logger.debug("Jogo {} não encontrado para deleção", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao deletar jogo {}: {}", id, e.getMessage());
            throw e;
        }
    }
}
