package br.com.fiap.techchallenge2.application.usecases.usuario;

import br.com.fiap.techchallenge2.application.dtos.usuario.NovoUsuarioDTO;
import br.com.fiap.techchallenge2.domain.entities.Usuario;
import br.com.fiap.techchallenge2.domain.exceptions.EmailExistenteException;
import br.com.fiap.techchallenge2.domain.gateways.IUsuarioGateway;

public class CadastrarUsuarioUseCase {

    IUsuarioGateway usuarioGateway;

    public CadastrarUsuarioUseCase(IUsuarioGateway usuarioGateway) {
        this.usuarioGateway = usuarioGateway;
    }

    public static CadastrarUsuarioUseCase create(IUsuarioGateway usuarioGateway) {
        return new CadastrarUsuarioUseCase(usuarioGateway);
    }

    public Usuario run(NovoUsuarioDTO novoUsuarioDTO) {
        Usuario usuarioExistente = usuarioGateway.buscarUsuarioPorEmail(novoUsuarioDTO.email());

        if (usuarioExistente != null) {
            throw new EmailExistenteException("Este email já está cadastrado!");
        }
        
        Usuario novoUsuario = new Usuario(novoUsuarioDTO.nome(), novoUsuarioDTO.email(), novoUsuarioDTO.tipoUsuario());

        return usuarioGateway.incluirUsuario(novoUsuario);
    }
}
