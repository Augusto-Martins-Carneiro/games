package com.sinodal.demo.model;

import com.sinodal.demo.enums.PlayerColor;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "games")
@Getter
@Setter
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "board_id")
    private Board board;

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL)
    private List<Player> players = new ArrayList<>();

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL)
    private List<Move> moves = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private PlayerColor currentTurn;

    private LocalDateTime startTime;
    private boolean finished;

    public Game() {
        this(true);
    }

    public Game(boolean initialize) {
        if (initialize) {
            this.board = new Board(true);
            this.board.setGame(this);
            this.currentTurn = PlayerColor.WHITE;
            this.startTime = LocalDateTime.now();
            this.finished = false;
            System.out.println("[INFO] Novo jogo criado - Turno: BRANCAS");
        }
    }

    public boolean makeMove(int fromRow, int fromCol, int toRow, int toCol) {
        try {
            Piece piece = board.getPieceAt(fromRow, fromCol);

            if (piece == null) {
                System.out.println("[DEBUG] Nenhuma peça na posição de origem");
                return false;
            }

            if (piece.getColor() != currentTurn) {
                System.out.println("[DEBUG] Não é o turno desta cor");
                return false;
            }

            boolean moved = board.movePiece(fromRow, fromCol, toRow, toCol);

            if (moved) {
                Move move = new Move(fromRow, fromCol, toRow, toCol);
                move.setGame(this);
                moves.add(move);

                switchTurn();
                System.out.println("[INFO] Turno trocado para: " + currentTurn);
            }

            return moved;
        } catch (Exception e) {
            System.err.println("[ERROR] Erro ao realizar movimento: " + e.getMessage());
            return false;
        }
    }

    private void switchTurn() {
        currentTurn = (currentTurn == PlayerColor.WHITE) ? PlayerColor.BLACK : PlayerColor.WHITE;
    }

}
