package br.com.fiap.techchallenge2.domain.gateways;

import java.util.List;
import java.util.UUID;

import br.com.fiap.techchallenge2.domain.entities.Usuario;

public interface IUsuarioGateway {
    
    List<Usuario> buscarTodosUsuarios();
    Usuario buscarUsuarioPorId(UUID id);
    Usuario buscarUsuarioPorEmail(String email);
    Usuario incluirUsuario(Usuario usuario);
    Usuario alterarUsuario(Usuario usuario);
    void deletarUsuario(UUID id);
}
