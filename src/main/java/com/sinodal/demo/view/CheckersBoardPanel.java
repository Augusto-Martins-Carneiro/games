package com.sinodal.demo.view;

import com.sinodal.demo.enums.PieceType;
import com.sinodal.demo.enums.PlayerColor;
import com.sinodal.demo.model.Board;
import com.sinodal.demo.model.Game;
import com.sinodal.demo.model.Piece;
import lombok.extern.slf4j.Slf4j;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

@Slf4j
public class CheckersBoardPanel extends JPanel {
    private static final int CELL_SIZE = 80;
    private static final int BOARD_SIZE = 8;
    private static final Color DARK_SQUARE = new Color(139, 69, 19);
    private static final Color LIGHT_SQUARE = new Color(245, 222, 179);
    private static final Color HIGHLIGHT_COLOR = new Color(144, 238, 144, 150);

    private Game game;
    private int selectedRow = -1;
    private int selectedCol = -1;

    public CheckersBoardPanel() {
        try {
            log.debug("Inicializando CheckersBoardPanel");

            this.game = new Game(true);
            log.debug("Novo jogo criado e tabuleiro inicializado com peças");

            setPreferredSize(new Dimension(CELL_SIZE * BOARD_SIZE, CELL_SIZE * BOARD_SIZE));
            setBackground(new Color(200, 200, 200));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    try {
                        handleClick(e.getX(), e.getY());
                    } catch (Exception ex) {
                        log.error("Erro ao processar clique: {}", ex.getMessage());
                        ex.printStackTrace();
                    }
                }
            });

            log.debug("CheckersBoardPanel inicializado com sucesso");
        } catch (Exception e) {
            log.error("Erro ao inicializar CheckersBoardPanel: {}", e.getMessage());
            e.printStackTrace();
        }
    }

    private void handleClick(int x, int y) {
        try {
            int col = x / CELL_SIZE;
            int row = y / CELL_SIZE;

            log.debug("Clique detectado em: linha={}, coluna={}", row, col);

            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
                log.debug("Clique fora do tabuleiro");
                return;
            }

            if (selectedRow == -1) {
                Piece piece = game.getBoard().getPieceAt(row, col);
                if (piece != null && piece.getColor() == game.getCurrentTurn()) {
                    selectedRow = row;
                    selectedCol = col;
                    log.debug("Peça selecionada: linha={}, coluna={}, cor={}", row, col, piece.getColor());
                    repaint();
                } else {
                    log.debug("Nenhuma peça válida para seleção nesta posição");
                }
            } else {
                log.debug("Tentando mover peça de ({},{}) para ({},{})", selectedRow, selectedCol, row, col);

                boolean moved = game.makeMove(selectedRow, selectedCol, row, col);
                selectedRow = -1;
                selectedCol = -1;
                repaint();

                if (moved) {
                    log.debug("Movimento realizado com sucesso. Turno agora é: {}", game.getCurrentTurn());
                    JOptionPane.showMessageDialog(this,
                            "✓ Movimento realizado!\nTurno: " + game.getCurrentTurn(),
                            "Movimento Realizado",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    log.debug("Movimento inválido");
                    JOptionPane.showMessageDialog(this,
                            "❌ Movimento inválido! Tente novamente.",
                            "Movimento Inválido",
                            JOptionPane.WARNING_MESSAGE);
                }
            }
        } catch (Exception e) {
            log.error("Erro ao processar clique: {}", e.getMessage());
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Erro ao processar movimento: " + e.getMessage(),
                    "Erro",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        try {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    Color squareColor = (row + col) % 2 == 0 ? LIGHT_SQUARE : DARK_SQUARE;
                    g2d.setColor(squareColor);
                    g2d.fillRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);

                    if (row == selectedRow && col == selectedCol) {
                        g2d.setColor(HIGHLIGHT_COLOR);
                        g2d.fillRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                    }

                    // Desenhar bordas do quadrado
                    g2d.setColor(new Color(100, 100, 100, 100));
                    g2d.setStroke(new BasicStroke(1));
                    g2d.drawRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                }
            }

            if (game != null && game.getBoard() != null) {
                Board board = game.getBoard();
                for (Piece piece : board.getPieces()) {
                    if (piece != null && piece.isActive()) {
                        drawPiece(g2d, piece);
                    }
                }
            }
        } catch (Exception e) {
            log.error("Erro ao desenhar componente: {}", e.getMessage());
            e.printStackTrace();
        }
    }

    private void drawPiece(Graphics2D g2d, Piece piece) {
        try {
            int x = piece.getCol() * CELL_SIZE + CELL_SIZE / 2;
            int y = piece.getRow() * CELL_SIZE + CELL_SIZE / 2;
            int radius = CELL_SIZE / 3;

            Color pieceColor = piece.getColor() == PlayerColor.WHITE ? Color.WHITE : Color.BLACK;
            Color borderColor = piece.getColor() == PlayerColor.WHITE ? Color.BLACK : Color.WHITE;

            g2d.setColor(pieceColor);
            g2d.fillOval(x - radius, y - radius, radius * 2, radius * 2);

            g2d.setColor(borderColor);
            g2d.setStroke(new BasicStroke(3));
            g2d.drawOval(x - radius, y - radius, radius * 2, radius * 2);

            if (piece.getType() == PieceType.KING) {
                g2d.setColor(borderColor);
                g2d.setFont(new Font("Arial", Font.BOLD, 40));
                FontMetrics fm = g2d.getFontMetrics();
                String crown = "♔";
                int textX = x - fm.stringWidth(crown) / 2;
                int textY = y + fm.getAscent() / 2 - 5;
                g2d.drawString(crown, textX, textY);
            }
        } catch (Exception e) {
            log.error("Erro ao desenhar peça: {}", e.getMessage());
            e.printStackTrace();
        }
    }

    public void resetGame() {
        try {
            log.debug("Reiniciando jogo");
            this.game = new Game(true);
            this.selectedRow = -1;
            this.selectedCol = -1;
            repaint();
            log.debug("Jogo reiniciado com sucesso");
        } catch (Exception e) {
            log.error("Erro ao reiniciar jogo: {}", e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao reiniciar jogo", e);
        }
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        try {
            log.debug("Definindo novo jogo");
            this.game = game;
            this.selectedRow = -1;
            this.selectedCol = -1;
            repaint();
            log.debug("Novo jogo definido com sucesso");
        } catch (Exception e) {
            log.error("Erro ao definir novo jogo: {}", e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Erro ao definir novo jogo", e);
        }
    }
}
