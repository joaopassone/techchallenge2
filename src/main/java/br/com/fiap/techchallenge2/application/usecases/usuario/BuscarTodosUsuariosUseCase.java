package br.com.fiap.techchallenge2.application.usecases.usuario;

import java.util.List;

import br.com.fiap.techchallenge2.domain.entities.Usuario;
import br.com.fiap.techchallenge2.domain.gateways.IUsuarioGateway;

public class BuscarTodosUsuariosUseCase {

    IUsuarioGateway usuarioGateway;

    public BuscarTodosUsuariosUseCase(IUsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public static BuscarTodosUsuariosUseCase create(IUsuarioGateway usuarioGateway) {
        return new BuscarTodosUsuariosUseCase(usuarioGateway);
    }

    public List<Usuario> run() {
        return usuarioGateway.buscarTodosUsuarios();
    }
}
