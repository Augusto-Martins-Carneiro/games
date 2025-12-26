package com.sinodal.demo;

import com.sinodal.demo.view.CheckersGameFrame;
import lombok.extern.slf4j.Slf4j;

import javax.swing.*;

@Slf4j
public class CheckersGUILauncher {
    public static void main(String[] args) {
        try {
            log.debug("Iniciando aplicação Swing da GUI de Damas");

            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            log.debug("Look and Feel do sistema aplicado com sucesso");

            SwingUtilities.invokeLater(() -> {
                try {
                    log.debug("Criando janela do jogo de Damas");
                    CheckersGameFrame frame = new CheckersGameFrame();
                    frame.setVisible(true);
                    log.debug("Janela do jogo exibida com sucesso");
                    System.out.println("\n========================================");
                    System.out.println("  JOGO DE DAMAS - SINODAL");
                    System.out.println("========================================");
                    System.out.println("✓ Aplicação iniciada com sucesso!");
                    System.out.println("✓ Clique nas peças para selecioná-las");
                    System.out.println("✓ Clique no quadrado de destino para mover");
                    System.out.println("========================================\n");
                } catch (Exception e) {
                    log.error("Erro ao criar a janela do jogo: {}", e.getMessage());
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(null,
                            "Erro ao iniciar o jogo: " + e.getMessage(),
                            "Erro de Inicialização",
                            JOptionPane.ERROR_MESSAGE);
                    System.exit(1);
                }
            });
        } catch (Exception e) {
            log.error("Erro crítico ao iniciar a aplicação: {}", e.getMessage());
            e.printStackTrace();
            System.err.println("❌ Erro ao iniciar aplicação: " + e.getMessage());
            System.exit(1);
        }
    }
}
