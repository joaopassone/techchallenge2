package br.com.fiap.techchallenge2.application.dtos.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public record AlterarUsuarioDTO(

    @NotEmpty(message = "O campo nome deve ser preenchido.")
    String nome,
    @Email(message = "O endereço de email não é valido.")
    @NotEmpty(message = "O campo email deve ser preenchido.")
    String email,
    int tipoUsuario
) {}
