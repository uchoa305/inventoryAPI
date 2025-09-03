
package com.uchoa.inventory.controller;

import com.uchoa.inventory.service.ProductEstoqueService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Slf4j
public class ProductEstoqueController {
    
    private final ProductEstoqueService productEstoqueService;
    
    /**
     * Consulta o estoque de um produto por ID
     * @param id ID do produto
     * @return ResponseEntity com a quantidade de estoque ou 404 se não encontrado
     */
    @GetMapping("/{id}")
    public ResponseEntity<Integer> consultarEstoque(@PathVariable Integer id) {
        log.info("Recebida requisição para consultar estoque do produto ID: {}", id);
        
        try {
            Optional<Integer> estoque = productEstoqueService.consultEstoqueById(id);
            
            if (estoque.isPresent()) {
                log.info("Estoque consultado com sucesso para produto ID {}: {} unidades", id, estoque.get());
                return ResponseEntity.ok(estoque.get());
            } else {
                log.warn("Produto com ID {} não encontrado no estoque", id);
                return ResponseEntity.notFound().build();
            }
            
        } catch (Exception e) {
            log.error("Erro ao consultar estoque para produto ID {}: {}", id, e.getMessage(), e);
            return ResponseEntity.internalServerError().build();
        }
    }
    
    /**
     * Atualiza o estoque de um produto diminuindo em 1 unidade
     * @param id ID do produto
     * @return ResponseEntity com status da operação
     */
    @PutMapping("/{id}/decrementar")
    public ResponseEntity<String> decrementarEstoque(@PathVariable Integer id) {
        log.info("Recebida requisição para decrementar estoque do produto ID: {}", id);
        
        try {
            boolean atualizado = productEstoqueService.atualizaEstoqueById(id);
            
            if (atualizado) {
                log.info("Estoque decrementado com sucesso para produto ID: {}", id);
                return ResponseEntity.ok("Estoque decrementado com sucesso");
            } else {
                log.warn("Não foi possível decrementar estoque para produto ID: {}", id);
                return ResponseEntity.badRequest().body("Produto não encontrado ou estoque insuficiente");
            }
            
        } catch (Exception e) {
            log.error("Erro ao decrementar estoque para produto ID {}: {}", id, e.getMessage(), e);
            return ResponseEntity.internalServerError().body("Erro interno do servidor");
        }
    }
}
