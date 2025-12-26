package com.sinodal.demo.controller;

import com.sinodal.demo.model.Piece;
import com.sinodal.demo.repositories.PieceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/pieces")
public class PieceController {

    private static final Logger logger = LoggerFactory.getLogger(PieceController.class);

    @Autowired
    private PieceRepository pieceRepository;

    @GetMapping
    public List<Piece> getAllPieces() {
        try {
            logger.debug("Iniciando busca de todas as peças");
            System.out.println("[API] GET /api/pieces - Listando todas as peças");
            List<Piece> pieces = pieceRepository.findAll();
            logger.debug("Retornando {} peças", pieces.size());
            return pieces;
        } catch (Exception e) {
            logger.error("Erro ao buscar peças: {}", e.getMessage());
            throw e;
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Piece> getPieceById(@PathVariable Long id) {
        try {
            logger.debug("Buscando peça com ID: {}", id);
            System.out.println("[API] GET /api/pieces/" + id);
            return pieceRepository.findById(id)
                    .map(piece -> {
                        logger.debug("Peça encontrada: {}", id);
                        return ResponseEntity.ok(piece);
                    })
                    .orElseGet(() -> {
                        logger.debug("Peça não encontrada: {}", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao buscar peça {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @PostMapping
    public Piece createPiece(@RequestBody Piece piece) {
        try {
            logger.debug("Criando nova peça");
            System.out.println("[API] POST /api/pieces - Criando nova peça");
            Piece savedPiece = pieceRepository.save(piece);
            logger.debug("Peça criada com ID: {}", savedPiece.getId());
            return savedPiece;
        } catch (Exception e) {
            logger.error("Erro ao criar peça: {}", e.getMessage());
            throw e;
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Piece> updatePiece(@PathVariable Long id, @RequestBody Piece pieceDetails) {
        try {
            logger.debug("Atualizando peça ID: {}", id);
            System.out.println("[API] PUT /api/pieces/" + id);
            return pieceRepository.findById(id)
                    .map(piece -> {
                        piece.setRow(pieceDetails.getRow());
                        piece.setCol(pieceDetails.getCol());
                        piece.setType(pieceDetails.getType());
                        piece.setActive(pieceDetails.isActive());
                        Piece updated = pieceRepository.save(piece);
                        logger.debug("Peça {} atualizada com sucesso", id);
                        return ResponseEntity.ok(updated);
                    })
                    .orElseGet(() -> {
                        logger.debug("Peça {} não encontrada para atualização", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao atualizar peça {}: {}", id, e.getMessage());
            throw e;
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePiece(@PathVariable Long id) {
        try {
            logger.debug("Deletando peça ID: {}", id);
            System.out.println("[API] DELETE /api/pieces/" + id);
            return pieceRepository.findById(id)
                    .map(piece -> {
                        pieceRepository.delete(piece);
                        logger.debug("Peça {} deletada com sucesso", id);
                        return ResponseEntity.ok().<Void>build();
                    })
                    .orElseGet(() -> {
                        logger.debug("Peça {} não encontrada para deleção", id);
                        return ResponseEntity.notFound().build();
                    });
        } catch (Exception e) {
            logger.error("Erro ao deletar peça {}: {}", id, e.getMessage());
            throw e;
        }
    }
}
