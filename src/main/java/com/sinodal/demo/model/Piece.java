package com.sinodal.demo.model;

import com.sinodal.demo.enums.PieceType;
import com.sinodal.demo.enums.PlayerColor;
import com.sinodal.demo.interfaces.Movable;
import com.sinodal.demo.model.Board;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "pieces")
@Getter
@Setter
@NoArgsConstructor
public class Piece implements Movable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PlayerColor color;

    @Enumerated(EnumType.STRING)
    private PieceType type;

    private int row;
    private int col;
    private boolean active;

    @ManyToOne
    @JoinColumn(name = "board_id")
    private Board board;

    public Piece(PlayerColor color, int row, int col) {
        this.color = color;
        this.row = row;
        this.col = col;
        this.type = PieceType.NORMAL;
        this.active = true;
    }

    @Override
    public boolean canMove(int fromRow, int fromCol, int toRow, int toCol) {
        try {
            int rowDiff = Math.abs(toRow - fromRow);
            int colDiff = Math.abs(toCol - fromCol);

            if (rowDiff != colDiff) {
                System.out.println("[DEBUG] Movimento inválido: não é diagonal");
                return false;
            }

            if (type == PieceType.KING) {
                System.out.println("[DEBUG] Dama pode mover em qualquer direção diagonal");
                return true;
            }

            if (color == PlayerColor.WHITE) {
                boolean canMoveWhite = toRow < fromRow;
                System.out.println("[DEBUG] Peça branca movendo: " + (canMoveWhite ? "válido" : "inválido"));
                return canMoveWhite;
            } else {
                boolean canMoveBlack = toRow > fromRow;
                System.out.println("[DEBUG] Peça preta movendo: " + (canMoveBlack ? "válido" : "inválido"));
                return canMoveBlack;
            }
        } catch (Exception e) {
            System.err.println("[ERROR] Erro ao verificar movimento: " + e.getMessage());
            return false;
        }
    }

    @Override
    public void move(int fromRow, int fromCol, int toRow, int toCol) {
        try {
            if (canMove(fromRow, fromCol, toRow, toCol)) {
                this.row = toRow;
                this.col = toCol;
                checkPromotion();
                System.out.println("[INFO] Peça movida para (" + toRow + ", " + toCol + ")");
            }
        } catch (Exception e) {
            System.err.println("[ERROR] Erro ao mover peça: " + e.getMessage());
        }
    }

    private void checkPromotion() {
        if (type == PieceType.NORMAL) {
            if ((color == PlayerColor.WHITE && row == 0) ||
                    (color == PlayerColor.BLACK && row == 7)) {
                this.type = PieceType.KING;
                System.out.println("[INFO] Peça promovida a DAMA!");
            }
        }
    }

}
