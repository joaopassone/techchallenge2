package br.com.fiap.techchallenge2.domain.gateways;

import java.util.List;

import br.com.fiap.techchallenge2.domain.entities.TipoUsuario;

public interface ITipoUsuarioGateway {
    
    List<TipoUsuario> buscarTodosTiposUsuarios();
    TipoUsuario buscarTipoUsuarioPorId(int id);
    TipoUsuario incluirTipoUsuario(TipoUsuario tipoUsuario);
    TipoUsuario alterarTipoUsuario(TipoUsuario tipoUsuario);
    void deletarTipoUsuario(int id);
}
