package br.com.fiap.techchallenge2.application.dtos.restaurante;

import org.hibernate.validator.constraints.UUID;

import jakarta.validation.constraints.NotEmpty;

public record AlterarRestauranteDTO(

    @NotEmpty(message = "O campo nome deve ser preenchido.")
    String nome,
    @NotEmpty(message = "O campo endereco deve ser preenchido.")
    String endereco,
    @NotEmpty(message = "O campo tipo de cozinha deve ser preenchido.")
    String tipoCozinha,
    @NotEmpty(message = "O campo horario de funcionamento deve ser preenchido.")
    String horarioFuncionamento,
    @NotEmpty(message = "O campo dono de restaurante deve ser preenchido.")
    @UUID(message = "O campo dono de restaurante deve ser preenchido corretamente.")
    String donoRestaurante
) {}
