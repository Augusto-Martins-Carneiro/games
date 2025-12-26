package com.sinodal.demo.model;

import com.sinodal.demo.enums.PlayerColor;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.sinodal.demo.model.Piece;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "boards")
@Getter
@Setter
@NoArgsConstructor
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "board", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Piece> pieces = new ArrayList<>();

    @OneToOne(mappedBy = "board")
    private Game game;

    public Board(boolean initialize) {
        if (initialize) {
            initializeBoard();
        }
    }

    private void initializeBoard() {
        try {
            System.out.println("[INFO] Inicializando tabuleiro de damas 8x8");

            // Peças pretas (linhas 0, 1, 2)
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 8; col++) {
                    if ((row + col) % 2 == 1) {
                        Piece piece = new Piece(PlayerColor.BLACK, row, col);
                        piece.setBoard(this);
                        pieces.add(piece);
                    }
                }
            }

            // Peças brancas (linhas 5, 6, 7)
            for (int row = 5; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    if ((row + col) % 2 == 1) {
                        Piece piece = new Piece(PlayerColor.WHITE, row, col);
                        piece.setBoard(this);
                        pieces.add(piece);
                    }
                }
            }

            System.out.println("[INFO] Tabuleiro inicializado com " + pieces.size() + " peças");
        } catch (Exception e) {
            System.err.println("[ERROR] Erro ao inicializar tabuleiro: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public Piece getPieceAt(int row, int col) {
        return pieces.stream()
                .filter(p -> p.isActive() && p.getRow() == row && p.getCol() == col)
                .findFirst()
                .orElse(null);
    }

    public boolean movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        try {
            Piece piece = getPieceAt(fromRow, fromCol);
            if (piece == null) {
                System.out.println("[DEBUG] Nenhuma peça na posição de origem");
                return false;
            }

            Piece targetPiece = getPieceAt(toRow, toCol);
            if (targetPiece != null) {
                System.out.println("[DEBUG] Posição de destino já ocupada");
                return false;
            }

            if (!piece.canMove(fromRow, fromCol, toRow, toCol)) {
                System.out.println("[DEBUG] Movimento não permitido para esta peça");
                return false;
            }

            int rowDiff = Math.abs(toRow - fromRow);
            if (rowDiff == 2) {
                int capturedRow = (fromRow + toRow) / 2;
                int capturedCol = (fromCol + toCol) / 2;
                Piece capturedPiece = getPieceAt(capturedRow, capturedCol);

                if (capturedPiece != null && capturedPiece.getColor() != piece.getColor()) {
                    capturedPiece.setActive(false);
                    System.out.println("[INFO] Peça capturada em (" + capturedRow + ", " + capturedCol + ")");
                }
            }

            piece.move(fromRow, fromCol, toRow, toCol);
            System.out.println("[INFO] Movimento realizado com sucesso");
            return true;

        } catch (Exception e) {
            System.err.println("[ERROR] Erro ao mover peça: " + e.getMessage());
            return false;
        }
    }

}
