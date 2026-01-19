package br.com.fiap.techchallenge2.application.dtos.tipoUsuario;

import jakarta.validation.constraints.NotEmpty;

public record AlterarTipoUsuarioDTO(

    @NotEmpty(message = "O campo nome do tipo de usuário deve ser preenchido.")
    String nomeTipoUsuario
) {}
