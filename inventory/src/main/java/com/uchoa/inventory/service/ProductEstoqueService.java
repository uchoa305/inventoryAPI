
package com.uchoa.inventory.service;

import java.util.Optional;

public interface ProductEstoqueService {
    
    /**
     * Consulta a quantidade de estoque de um produto
     * @param id ID do produto
     * @return Optional contendo a quantidade de estoque ou empty se não encontrado
     */
    Optional<Integer> consultEstoqueById(Integer id);
    
    /**
     * Atualiza o estoque diminuindo em 1 unidade
     * @param id ID do produto
     * @return true se a atualização foi bem-sucedida, false caso contrário
     */
    boolean atualizaEstoqueById(Integer id);
}
