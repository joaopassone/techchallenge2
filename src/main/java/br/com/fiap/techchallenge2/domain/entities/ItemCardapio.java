package br.com.fiap.techchallenge2.domain.entities;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode
public class ItemCardapio {
    
    private int id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private String disponibilidadeApenasRestaurante;
    private String foto;

    public ItemCardapio(String nome, String descricao, BigDecimal preco, String disponibilidadeApenasRestaurante,
            String foto) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.disponibilidadeApenasRestaurante = disponibilidadeApenasRestaurante;
        this.foto = foto;
    }

}
