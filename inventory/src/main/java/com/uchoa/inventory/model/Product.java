package com.uchoa.inventory.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_produtoUnidade")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "nome", nullable = false, length = 255)
    private String nome;
    
    @Column(name = "num_serie", nullable = false, length = 255)
    private String num_serie;
    
    @Column(name = "dataSelect")
    private LocalDateTime dataSelect;
    
    @Column(name = "preSelect")
    private Boolean preSelect;
    
    @Column(name = "id_produtoEstoque")
    private Integer idProdutoEstoque;
}
