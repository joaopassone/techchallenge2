package br.com.fiap.techchallenge2.infrastructure.adapters;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import br.com.fiap.techchallenge2.domain.entities.Usuario;
import br.com.fiap.techchallenge2.domain.exceptions.TipoUsuarioInexistenteException;
import br.com.fiap.techchallenge2.domain.exceptions.UsuarioInexistenteException;
import br.com.fiap.techchallenge2.domain.gateways.IUsuarioGateway;
import br.com.fiap.techchallenge2.domain.repositories.TipoUsuarioRepository;
import br.com.fiap.techchallenge2.domain.repositories.UsuarioRepository;
import br.com.fiap.techchallenge2.infrastructure.models.TipoUsuarioModel;
import br.com.fiap.techchallenge2.infrastructure.models.UsuarioModel;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class UsuarioRepositoryAdapter implements IUsuarioGateway {

    UsuarioRepository repository;
    TipoUsuarioRepository tipoUsuarioRepository;

    public UsuarioRepositoryAdapter(UsuarioRepository repository, TipoUsuarioRepository tipoUsuarioRepository) {
        this.repository = repository;
        this.tipoUsuarioRepository = tipoUsuarioRepository;
    }

    @Override
    public List<Usuario> buscarTodosUsuarios() {
        List<UsuarioModel> listaUsuarios = repository.findAll();
        List<Usuario> listaRetorno = new ArrayList<>();

        for (UsuarioModel usuarioModel: listaUsuarios) {
            Usuario usuario = new Usuario(usuarioModel.getId(), usuarioModel.getNome(), usuarioModel.getEmail(), usuarioModel.getTipoUsuario().getId());
            listaRetorno.add(usuario);
        }

        return listaRetorno;
    }

    @Override
    public Usuario buscarUsuarioPorId(UUID id) {
        Optional<UsuarioModel> optionalUsuario = repository.findById(id);
        UsuarioModel usuario = new UsuarioModel();

        if (optionalUsuario.isPresent()) {
            usuario = optionalUsuario.get();
        } else {
            throw new UsuarioInexistenteException("Usuário não encontrado.");
        }

        return new Usuario(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getTipoUsuario().getId());
    }

    @Override
    public Usuario buscarUsuarioPorEmail(String email) {
        UsuarioModel usuario = repository.findByEmail(email);

        if (usuario == null) {
            return null;
        }

        return new Usuario(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getTipoUsuario().getId());
    }

    @Override
    public Usuario incluirUsuario(Usuario usuario) {
        
        Optional<TipoUsuarioModel> tipoUsuario = tipoUsuarioRepository.findById(usuario.getTipoUsuario());

        if (tipoUsuario.isEmpty()) {
            throw new TipoUsuarioInexistenteException("Tipo de usuário inexistente.");
        }

        UsuarioModel novoUsuario = new UsuarioModel();
        novoUsuario.setId(usuario.getId());
        novoUsuario.setNome(usuario.getNome());
        novoUsuario.setEmail(usuario.getEmail());
        novoUsuario.setTipoUsuario(tipoUsuario.get());

        UsuarioModel usuarioModel = repository.save(novoUsuario);

        return new Usuario(usuarioModel.getId(), usuarioModel.getNome(), usuarioModel.getEmail(), usuarioModel.getTipoUsuario().getId());
    }

    @Override
    public Usuario alterarUsuario(Usuario usuario) {

        this.buscarUsuarioPorId(usuario.getId());
        return this.incluirUsuario(usuario);
    }

    @Override
    public void deletarUsuario(UUID id) {
        repository.deleteById(id);
    } 
    
}
