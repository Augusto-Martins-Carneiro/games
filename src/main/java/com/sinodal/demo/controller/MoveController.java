package com.sinodal.demo.controller;

import com.sinodal.demo.model.Move;
import com.sinodal.demo.repositories.MoveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/moves")
public class MoveController {

    private static final Logger logger = LoggerFactory.getLogger(MoveController.class);

    @Autowired
    private MoveRepository moveRepository;

    @GetMapping
    public List<Move> getAllMoves() {
        try {
            logger.debug("Iniciando busca de todos os movimentos");
            System.out.println("[API] GET /api/moves - Listando todos os movimentos");
            List<Move> moves = moveRepository.findAll();
            logger.debug("Retornando {} movimentos", moves.size());
            return moves;
        } catch (Exception e) {
            logger.error("Erro ao buscar movimentos: {}", e.getMessage());
            throw e;
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Move> getMoveById(@PathVariable Long id) {
        try {
            logger.debug("Buscando movimento com ID: {}", id);
            System.out.println("[API] GET /api/moves/" + id);
            return moveRepository.findById(id)
                    .map(move -> {
                        logger.debug("Movimento encontrado: {}", id);
                        return ResponseEntity.ok(move);
                    })
                    .orElseGet(() -> {
                        logger.debug("Movimento não encontrado: {}", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao buscar movimento {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @PostMapping
    public Move createMove(@RequestBody Move move) {
        try {
            logger.debug("Criando novo movimento");
            System.out.println("[API] POST /api/moves - Criando novo movimento");
            Move savedMove = moveRepository.save(move);
            logger.debug("Movimento criado com ID: {}", savedMove.getId());
            return savedMove;
        } catch (Exception e) {
            logger.error("Erro ao criar movimento: {}", e.getMessage());
            throw e;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Move> updateMove(@PathVariable Long id, @RequestBody Move moveDetails) {
        try {
            logger.debug("Atualizando movimento ID: {}", id);
            System.out.println("[API] PUT /api/moves/" + id);
            return moveRepository.findById(id)
                    .map(move -> {
                        move.setFromRow(moveDetails.getFromRow());
                        move.setFromCol(moveDetails.getFromCol());
                        move.setToRow(moveDetails.getToRow());
                        move.setToCol(moveDetails.getToCol());
                        Move updated = moveRepository.save(move);
                        logger.debug("Movimento {} atualizado com sucesso", id);
                        return ResponseEntity.ok(updated);
                    })
                    .orElseGet(() -> {
                        logger.debug("Movimento {} não encontrado para atualização", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao atualizar movimento {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMove(@PathVariable Long id) {
        try {
            logger.debug("Deletando movimento ID: {}", id);
            System.out.println("[API] DELETE /api/moves/" + id);
            return moveRepository.findById(id)
                    .map(move -> {
                        moveRepository.delete(move);
                        logger.debug("Movimento {} deletado com sucesso", id);
                        return ResponseEntity.ok().<Void>build();
                    })
                    .orElseGet(() -> {
                        logger.debug("Movimento {} não encontrado para deleção", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao deletar movimento {}: {}", id, e.getMessage());
            throw e;
        }
    }
}
