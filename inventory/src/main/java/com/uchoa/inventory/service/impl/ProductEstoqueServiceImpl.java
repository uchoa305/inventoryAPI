
package com.uchoa.inventory.service.impl;

import com.uchoa.inventory.model.ProductEstoque;
import com.uchoa.inventory.repository.ProductEstoqueRepository;
import com.uchoa.inventory.service.ProductEstoqueService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ProductEstoqueServiceImpl implements ProductEstoqueService {
    
    private final ProductEstoqueRepository repository;
    
@Override
@Transactional(readOnly = true)
public Optional<Integer> consultEstoqueById(Integer id) {
    log.debug("Consultando estoque para produto ID: {}", id);
    
    if (id == null) {
        log.warn("ID do produto não pode ser nulo");
        return Optional.empty();
    }
    
    try {
        Optional<Integer> quantidade = repository.findQuantidadeEstoqueById(id);
        
        if (quantidade.isPresent()) {
            log.debug("Produto encontrado no estoque ID {}: {} unidades", id, quantidade.get());
        } else {
            log.debug("Produto com ID {} não encontrado no estoque", id);
        }
        
        return quantidade;
        
    } catch (Exception e) {
        log.error("Erro ao consultar estoque para produto ID {}: {}", id, e.getMessage(), e);
        return Optional.empty();
    }
}

@Override
public boolean atualizaEstoqueById(Integer id) {
    log.debug("Atualizando estoque (diminuindo em 1) para produto ID: {}", id);
    
    if (id == null) {
        log.warn("ID do produto não pode ser nulo");
        return false;
    }
    
    try {
        Optional<ProductEstoque> produtoOpt = repository.findById(id);
        
        if (produtoOpt.isEmpty()) {
            log.warn("Produto com ID {} não encontrado", id);
            return false;
        }
        
        ProductEstoque produto = produtoOpt.get();
        Integer quantidadeAtual = produto.getQtdeEstoque();
        
        if (quantidadeAtual == null || quantidadeAtual <= 0) {
            log.warn("Produto ID {} não possui estoque suficiente para atualização. Estoque atual: {}", 
                    id, quantidadeAtual);
            return false;
        }
        
        // Atualiza o estoque diminuindo em 1
        Integer novaQuantidade = quantidadeAtual - 1;
        produto.setQtdeEstoque(novaQuantidade);
        repository.save(produto);
        
        log.info("Estoque atualizado com sucesso para produto ID {}: {} -> {}", 
                id, quantidadeAtual, novaQuantidade);
        
        return true;
        
    } catch (Exception e) {
        log.error("Erro ao atualizar estoque para produto ID {}: {}", id, e.getMessage(), e);
        return false;
    }
}
}
