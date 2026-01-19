package br.com.fiap.techchallenge2.application.usecases.tipoUsuario;

import br.com.fiap.techchallenge2.application.dtos.tipoUsuario.NovoTipoUsuarioDTO;
import br.com.fiap.techchallenge2.domain.entities.TipoUsuario;
import br.com.fiap.techchallenge2.domain.gateways.ITipoUsuarioGateway;

public class CadastrarTipoUsuarioUseCase {

    ITipoUsuarioGateway tipoUsuarioGateway;

    public CadastrarTipoUsuarioUseCase(ITipoUsuarioGateway tipoUsuarioGateway) {
        this.tipoUsuarioGateway = tipoUsuarioGateway;
    }

    public static CadastrarTipoUsuarioUseCase create(ITipoUsuarioGateway tipoUsuarioGateway) {
        return new CadastrarTipoUsuarioUseCase(tipoUsuarioGateway);
    }

    public TipoUsuario run(NovoTipoUsuarioDTO novoTipoTipoUsuarioDTO) {  
        TipoUsuario novoTipoUsuario = new TipoUsuario(novoTipoTipoUsuarioDTO.nomeTipoUsuario());

        return tipoUsuarioGateway.incluirTipoUsuario(novoTipoUsuario);
    }
}
