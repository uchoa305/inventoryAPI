
package com.uchoa.inventory.repository;

import com.uchoa.inventory.model.ProductEstoque;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface ProductEstoqueRepository extends JpaRepository<ProductEstoque, Integer> {
    
    // Consultar quantidade de estoque por ID do produto
    @Query("SELECT p.qtdeEstoque FROM ProductEstoque p WHERE p.id = :id")
    Optional<Integer> findQuantidadeEstoqueById(@Param("id") Integer id);
    
    
}
