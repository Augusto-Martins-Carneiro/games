package com.sinodal.demo.factory;

import com.sinodal.demo.enums.PlayerColor;
import com.sinodal.demo.model.Game;
import com.sinodal.demo.model.Player;
import org.springframework.stereotype.Component;


@Component
public class GameFactory {

    public static Game createStandardGame(String player1Name, String player2Name) {
        try {
            System.out.println("[FACTORY] Criando jogo padrão - Padrão Factory aplicado");

            Game game = new Game();

            Player player1 = new Player(player1Name, PlayerColor.WHITE);
            Player player2 = new Player(player2Name, PlayerColor.BLACK);

            player1.setGame(game);
            player2.setGame(game);

            game.getPlayers().add(player1);
            game.getPlayers().add(player2);

            System.out.println("[FACTORY] Jogo criado com jogadores: " + player1Name + " (BRANCAS) vs " + player2Name + " (PRETAS)");

            return game;
        } catch (Exception e) {
            System.err.println("[ERROR] Erro ao criar jogo via Factory: " + e.getMessage());
            return null;
        }
    }

    public static Game createQuickGame() {
        System.out.println("[FACTORY] Criando jogo rápido - Padrão Factory aplicado");
        return createStandardGame("Jogador 1", "Jogador 2");
    }
}
