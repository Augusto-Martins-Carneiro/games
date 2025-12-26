package com.sinodal.demo.singleton;

import com.sinodal.demo.model.Game;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;


@Component
public class GameManager {
    private static GameManager instance;
    private Map<Long, Game> activeGames;
    private Long nextGameId;

    private GameManager() {
        this.activeGames = new HashMap<>();
        this.nextGameId = 1L;
        System.out.println("[SINGLETON] GameManager inicializado - Padrão Singleton aplicado");
    }

    public static GameManager getInstance() {
        if (instance == null) {
            synchronized (GameManager.class) {
                if (instance == null) {
                    instance = new GameManager();
                    System.out.println("[SINGLETON] Nova instância criada (thread-safe)");
                }
            }
        }
        return instance;
    }

    public Long registerGame(Game game) {
        try {
            Long gameId = nextGameId++;
            game.setId(gameId);
            activeGames.put(gameId, game);
            System.out.println("[SINGLETON] Jogo registrado com ID: " + gameId);
            return gameId;
        } catch (Exception e) {
            System.err.println("[ERROR] Erro ao registrar jogo: " + e.getMessage());
            return null;
        }
    }

    public Game getGame(Long gameId) {
        return activeGames.get(gameId);
    }

    public void removeGame(Long gameId) {
        activeGames.remove(gameId);
        System.out.println("[SINGLETON] Jogo removido: " + gameId);
    }

    public int getActiveGamesCount() {
        return activeGames.size();
    }
}
