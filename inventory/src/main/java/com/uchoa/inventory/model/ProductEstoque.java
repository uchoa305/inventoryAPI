package com.uchoa.inventory.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;

@Entity
@Table(name = "tb_produtoestoque")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductEstoque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;
    
    @Column(name = "nome", nullable = false, length = 255)
    private String nome;
    
    @Column(name = "fabricante", length = 255)
    private String fabricante;
    
    @Column(name = "valor")
    private Float valor;
    
    @Column(name = "modelo", length = 255)
    private String modelo;
    
    @Column(name = "qtdeestoque")
    private Integer qtdeEstoque;
    
    @Column(name = "id_tipo_produto")
    private Integer idTipoProduto; // FK para tabela de tipo de produto

}