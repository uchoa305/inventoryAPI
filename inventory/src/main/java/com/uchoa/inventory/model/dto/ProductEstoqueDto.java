
package com.uchoa.inventory.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductEstoqueDto {
    private Integer id;
    private String nome;
    private String fabricante;
    private Float valor;
    private String modelo;
    private Integer qtdeEstoque;
    private Integer idTipoProduto;
}
