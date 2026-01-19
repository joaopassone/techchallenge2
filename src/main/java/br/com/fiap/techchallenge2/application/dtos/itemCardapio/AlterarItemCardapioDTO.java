package br.com.fiap.techchallenge2.application.dtos.itemCardapio;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

public record AlterarItemCardapioDTO(

    @NotEmpty(message = "O campo nome deve ser preenchido.")
    String nome,
    @NotEmpty(message = "O campo descrição deve ser preenchido.")
    String descricao,
    @DecimalMin(value = "0.00", message = "O campo deve possuir valor positivo.")
    @Digits(integer = 5, fraction = 2, message = "O campo deve conter 2 casas decimais.")
    BigDecimal preco,
    @Pattern(regexp = "^[SN]$", message = "O valor deste campo deve ser apenas 'S' ou 'N'.")
    String disponibilidadeApenasRestaurante,
    String foto
) {}
