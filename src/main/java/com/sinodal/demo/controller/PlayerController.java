package com.sinodal.demo.controller;

import com.sinodal.demo.model.Player;
import com.sinodal.demo.repositories.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private static final Logger logger = LoggerFactory.getLogger(PlayerController.class);

    @Autowired
    private PlayerRepository playerRepository;

    @GetMapping
    public List<Player> getAllPlayers() {
        try {
            logger.debug("Iniciando busca de todos os jogadores");
            System.out.println("[API] GET /api/players - Listando todos os jogadores");
            List<Player> players = playerRepository.findAll();
            logger.debug("Retornando {} jogadores", players.size());
            return players;
        } catch (Exception e) {
            logger.error("Erro ao buscar jogadores: {}", e.getMessage());
            throw e;
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Player> getPlayerById(@PathVariable Long id) {
        try {
            logger.debug("Buscando jogador com ID: {}", id);
            System.out.println("[API] GET /api/players/" + id);
            return playerRepository.findById(id)
                    .map(player -> {
                        logger.debug("Jogador encontrado: {}", id);
                        return ResponseEntity.ok(player);
                    })
                    .orElseGet(() -> {
                        logger.debug("Jogador não encontrado: {}", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao buscar jogador {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @PostMapping
    public Player createPlayer(@RequestBody Player player) {
        try {
            logger.debug("Criando novo jogador");
            System.out.println("[API] POST /api/players - Criando novo jogador");
            Player savedPlayer = playerRepository.save(player);
            logger.debug("Jogador criado com ID: {}", savedPlayer.getId());
            return savedPlayer;
        } catch (Exception e) {
            logger.error("Erro ao criar jogador: {}", e.getMessage());
            throw e;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Player> updatePlayer(@PathVariable Long id, @RequestBody Player playerDetails) {
        try {
            logger.debug("Atualizando jogador ID: {}", id);
            System.out.println("[API] PUT /api/players/" + id);
            return playerRepository.findById(id)
                    .map(player -> {
                        player.setName(playerDetails.getName());
                        player.setColor(playerDetails.getColor());
                        Player updated = playerRepository.save(player);
                        logger.debug("Jogador {} atualizado com sucesso", id);
                        return ResponseEntity.ok(updated);
                    })
                    .orElseGet(() -> {
                        logger.debug("Jogador {} não encontrado para atualização", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao atualizar jogador {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlayer(@PathVariable Long id) {
        try {
            logger.debug("Deletando jogador ID: {}", id);
            System.out.println("[API] DELETE /api/players/" + id);
            return playerRepository.findById(id)
                    .map(player -> {
                        playerRepository.delete(player);
                        logger.debug("Jogador {} deletado com sucesso", id);
                        return ResponseEntity.ok().<Void>build();
                    })
                    .orElseGet(() -> {
                        logger.debug("Jogador {} não encontrado para deleção", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao deletar jogador {}: {}", id, e.getMessage());
            throw e;
        }
    }
}
