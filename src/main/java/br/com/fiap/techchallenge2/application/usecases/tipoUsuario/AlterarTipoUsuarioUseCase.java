package br.com.fiap.techchallenge2.application.usecases.tipoUsuario;

import br.com.fiap.techchallenge2.application.dtos.tipoUsuario.AlterarTipoUsuarioDTO;
import br.com.fiap.techchallenge2.domain.entities.TipoUsuario;
import br.com.fiap.techchallenge2.domain.gateways.ITipoUsuarioGateway;

public class AlterarTipoUsuarioUseCase {
    
    ITipoUsuarioGateway tipoUsuarioGateway;

    public AlterarTipoUsuarioUseCase(ITipoUsuarioGateway tipoUsuarioGateway) {
        this.tipoUsuarioGateway = tipoUsuarioGateway;
    }

    public static AlterarTipoUsuarioUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) {
        return new AlterarTipoUsuarioUseCase(tipoUsuarioGateway);
    }

    public TipoUsuario run(int id, AlterarTipoUsuarioDTO tipoUsuarioDTO) {

        TipoUsuario tipoUsuario = new TipoUsuario(id, tipoUsuarioDTO.nomeTipoUsuario());

        return tipoUsuarioGateway.alterarTipoUsuario(tipoUsuario);
    }
}
