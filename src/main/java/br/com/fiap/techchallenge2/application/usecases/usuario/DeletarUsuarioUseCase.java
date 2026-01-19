package br.com.fiap.techchallenge2.application.usecases.usuario;

import java.util.UUID;

import br.com.fiap.techchallenge2.domain.gateways.IUsuarioGateway;

public class DeletarUsuarioUseCase {
    
    IUsuarioGateway usuarioGateway;

    public DeletarUsuarioUseCase(IUsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public static DeletarUsuarioUseCase create(IUsuarioGateway usuarioGateway) {
        return new DeletarUsuarioUseCase(usuarioGateway);
    }

    public void run(UUID id) {
        usuarioGateway.deletarUsuario(id);
    }
}
