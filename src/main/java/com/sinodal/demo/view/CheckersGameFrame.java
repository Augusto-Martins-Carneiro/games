package com.sinodal.demo.view;

import com.sinodal.demo.model.Game;
import lombok.extern.slf4j.Slf4j;

import javax.swing.*;
import java.awt.*;

@Slf4j
public class CheckersGameFrame extends JFrame {
    private CheckersBoardPanel boardPanel;

    public CheckersGameFrame() {
        try {
            log.debug("Inicializando CheckersGameFrame");

            setTitle("Jogo de Damas - Sinodal");
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setResizable(false);

            boardPanel = new CheckersBoardPanel();
            log.debug("Painel do tabuleiro criado com sucesso");

            // Criar painel de controle
            JPanel controlPanel = new JPanel();
            controlPanel.setBackground(new Color(200, 200, 200));
            controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JButton resetButton = new JButton("🔄 Reiniciar Jogo");
            JButton newGameButton = new JButton("✨ Novo Jogo");
            JLabel statusLabel = new JLabel("Turno: Peças Brancas");

            resetButton.addActionListener(e -> {
                try {
                    log.debug("Botão Reiniciar pressionado");
                    boardPanel.resetGame();
                    statusLabel.setText("Turno: Peças Brancas");
                    JOptionPane.showMessageDialog(this,
                            "✓ Jogo reiniciado com sucesso!",
                            "Reiniciar",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    log.error("Erro ao reiniciar jogo: {}", ex.getMessage());
                    JOptionPane.showMessageDialog(this,
                            "Erro ao reiniciar: " + ex.getMessage(),
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            });

            newGameButton.addActionListener(e -> {
                try {
                    log.debug("Botão Novo Jogo pressionado");
                    boardPanel.setGame(new Game());
                    statusLabel.setText("Turno: Peças Brancas");
                    JOptionPane.showMessageDialog(this,
                            "✓ Novo jogo criado com sucesso!",
                            "Novo Jogo",
                            JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    log.error("Erro ao criar novo jogo: {}", ex.getMessage());
                    JOptionPane.showMessageDialog(this,
                            "Erro ao criar novo jogo: " + ex.getMessage(),
                            "Erro",
                            JOptionPane.ERROR_MESSAGE);
                }
            });

            controlPanel.add(resetButton);
            controlPanel.add(new JSeparator(JSeparator.VERTICAL));
            controlPanel.add(statusLabel);
            controlPanel.add(new JSeparator(JSeparator.VERTICAL));
            controlPanel.add(newGameButton);

            setLayout(new BorderLayout());
            add(boardPanel, BorderLayout.CENTER);
            add(controlPanel, BorderLayout.SOUTH);

            pack();
            setLocationRelativeTo(null);

            log.debug("CheckersGameFrame inicializado com sucesso");
        } catch (Exception e) {
            log.error("Erro ao inicializar CheckersGameFrame: {}", e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
