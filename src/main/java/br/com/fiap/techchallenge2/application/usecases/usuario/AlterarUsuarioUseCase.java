package br.com.fiap.techchallenge2.application.usecases.usuario;

import java.util.UUID;

import br.com.fiap.techchallenge2.application.dtos.usuario.AlterarUsuarioDTO;
import br.com.fiap.techchallenge2.domain.entities.Usuario;
import br.com.fiap.techchallenge2.domain.gateways.IUsuarioGateway;

public class AlterarUsuarioUseCase {
    
    IUsuarioGateway usuarioGateway;

    public AlterarUsuarioUseCase(IUsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public static AlterarUsuarioUseCase create(IUsuarioGateway usuarioGateway) {
        return new AlterarUsuarioUseCase(usuarioGateway);
    }

    public Usuario run(UUID id, AlterarUsuarioDTO usuarioDTO) {

        Usuario usuario = new Usuario(id, usuarioDTO.nome(), usuarioDTO.email(), usuarioDTO.tipoUsuario());

        return usuarioGateway.alterarUsuario(usuario);
    }
}
