package br.com.fiap.techchallenge2.application.usecases.tipoUsuario;

import br.com.fiap.techchallenge2.domain.gateways.ITipoUsuarioGateway;

public class DeletarTipoUsuarioUseCase {
    
    ITipoUsuarioGateway tipoUsuarioGateway;

    public DeletarTipoUsuarioUseCase(ITipoUsuarioGateway tipoUsuarioGateway) {
        this.tipoUsuarioGateway = tipoUsuarioGateway;
    }

    public static DeletarTipoUsuarioUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) {
        return new DeletarTipoUsuarioUseCase(tipoUsuarioGateway);
    }

    public void run(int id) {
        tipoUsuarioGateway.deletarTipoUsuario(id);
    }
}
