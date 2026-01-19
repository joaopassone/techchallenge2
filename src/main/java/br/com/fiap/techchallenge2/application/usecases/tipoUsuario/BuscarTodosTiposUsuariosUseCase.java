package br.com.fiap.techchallenge2.application.usecases.tipoUsuario;

import java.util.List;

import br.com.fiap.techchallenge2.domain.entities.TipoUsuario;
import br.com.fiap.techchallenge2.domain.gateways.ITipoUsuarioGateway;

public class BuscarTodosTiposUsuariosUseCase {

    ITipoUsuarioGateway tipoUsuarioGateway;

    public BuscarTodosTiposUsuariosUseCase(ITipoUsuarioGateway tipoUsuarioGateway) {
        this.tipoUsuarioGateway = tipoUsuarioGateway;
    }

    public static BuscarTodosTiposUsuariosUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) {
        return new BuscarTodosTiposUsuariosUseCase(tipoUsuarioGateway);
    }

    public List<TipoUsuario> run() {
        return tipoUsuarioGateway.buscarTodosTiposUsuarios();
    }
}
