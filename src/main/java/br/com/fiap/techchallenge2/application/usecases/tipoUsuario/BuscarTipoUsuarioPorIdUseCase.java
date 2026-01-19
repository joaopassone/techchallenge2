package br.com.fiap.techchallenge2.application.usecases.tipoUsuario;

import br.com.fiap.techchallenge2.domain.entities.TipoUsuario;
import br.com.fiap.techchallenge2.domain.gateways.ITipoUsuarioGateway;

public class BuscarTipoUsuarioPorIdUseCase {
    
    ITipoUsuarioGateway tipoUsuarioGateway;

    public BuscarTipoUsuarioPorIdUseCase(ITipoUsuarioGateway tipoUsuarioGateway) {
        this.tipoUsuarioGateway = tipoUsuarioGateway;
    }

    public static BuscarTipoUsuarioPorIdUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) {
        return new BuscarTipoUsuarioPorIdUseCase(tipoUsuarioGateway);
    }

    public TipoUsuario run(int id) {
        return tipoUsuarioGateway.buscarTipoUsuarioPorId(id);
    }
}
