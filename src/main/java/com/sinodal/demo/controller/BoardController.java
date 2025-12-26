package com.sinodal.demo.controller;

import com.sinodal.demo.model.Board;
import com.sinodal.demo.repositories.BoardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
public class BoardController {

    private static final Logger logger = LoggerFactory.getLogger(BoardController.class);

    @Autowired
    private BoardRepository boardRepository;

    @GetMapping
    public List<Board> getAllBoards() {
        try {
            logger.debug("Iniciando busca de todos os tabuleiros");
            System.out.println("[API] GET /api/boards - Listando todos os tabuleiros");
            List<Board> boards = boardRepository.findAll();
            logger.debug("Retornando {} tabuleiros", boards.size());
            return boards;
        } catch (Exception e) {
            logger.error("Erro ao buscar tabuleiros: {}", e.getMessage());
            throw e;
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Board> getBoardById(@PathVariable Long id) {
        try {
            logger.debug("Buscando tabuleiro com ID: {}", id);
            System.out.println("[API] GET /api/boards/" + id);
            return boardRepository.findById(id)
                    .map(board -> {
                        logger.debug("Tabuleiro encontrado: {}", id);
                        return ResponseEntity.ok(board);
                    })
                    .orElseGet(() -> {
                        logger.debug("Tabuleiro não encontrado: {}", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao buscar tabuleiro {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @PostMapping
    public Board createBoard(@RequestBody Board board) {
        try {
            logger.debug("Criando novo tabuleiro");
            System.out.println("[API] POST /api/boards - Criando novo tabuleiro");
            Board savedBoard = boardRepository.save(board);
            logger.debug("Tabuleiro criado com ID: {}", savedBoard.getId());
            return savedBoard;
        } catch (Exception e) {
            logger.error("Erro ao criar tabuleiro: {}", e.getMessage());
            throw e;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Board> updateBoard(@PathVariable Long id, @RequestBody Board boardDetails) {
        try {
            logger.debug("Atualizando tabuleiro ID: {}", id);
            System.out.println("[API] PUT /api/boards/" + id);
            return boardRepository.findById(id)
                    .map(board -> {
                        board.setPieces(boardDetails.getPieces());
                        Board updated = boardRepository.save(board);
                        logger.debug("Tabuleiro {} atualizado com sucesso", id);
                        return ResponseEntity.ok(updated);
                    })
                    .orElseGet(() -> {
                        logger.debug("Tabuleiro {} não encontrado para atualização", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao atualizar tabuleiro {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoard(@PathVariable Long id) {
        try {
            logger.debug("Deletando tabuleiro ID: {}", id);
            System.out.println("[API] DELETE /api/boards/" + id);
            return boardRepository.findById(id)
                    .map(board -> {
                        boardRepository.delete(board);
                        logger.debug("Tabuleiro {} deletado com sucesso", id);
                        return ResponseEntity.ok().<Void>build();
                    })
                    .orElseGet(() -> {
                        logger.debug("Tabuleiro {} não encontrado para deleção", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao deletar tabuleiro {}: {}", id, e.getMessage());
            throw e;
        }
    }
}
