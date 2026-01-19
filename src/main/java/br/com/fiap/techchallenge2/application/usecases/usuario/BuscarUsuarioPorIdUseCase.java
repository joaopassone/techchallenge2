package br.com.fiap.techchallenge2.application.usecases.usuario;

import java.util.UUID;

import br.com.fiap.techchallenge2.domain.entities.Usuario;
import br.com.fiap.techchallenge2.domain.gateways.IUsuarioGateway;

public class BuscarUsuarioPorIdUseCase {
    
    IUsuarioGateway usuarioGateway;

    public BuscarUsuarioPorIdUseCase(IUsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public static BuscarUsuarioPorIdUseCase create(IUsuarioGateway usuarioGateway) {
        return new BuscarUsuarioPorIdUseCase(usuarioGateway);
    }

    public Usuario run(UUID id) {
        return usuarioGateway.buscarUsuarioPorId(id);
    }
}
