package br.com.fiap.techchallenge2.infrastructure.adapters;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.com.fiap.techchallenge2.domain.entities.TipoUsuario;
import br.com.fiap.techchallenge2.domain.exceptions.TipoUsuarioInexistenteException;
import br.com.fiap.techchallenge2.domain.gateways.ITipoUsuarioGateway;
import br.com.fiap.techchallenge2.domain.repositories.TipoUsuarioRepository;
import br.com.fiap.techchallenge2.infrastructure.models.TipoUsuarioModel;

public class TipoUsuarioRepositoryAdapter implements ITipoUsuarioGateway {

    TipoUsuarioRepository repository;

    public TipoUsuarioRepositoryAdapter(TipoUsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<TipoUsuario> buscarTodosTiposUsuarios() {
        List<TipoUsuarioModel> listaTiposUsuarios = repository.findAll();
        List<TipoUsuario> listaRetorno = new ArrayList<>();

        for (TipoUsuarioModel tipoUsuarioModel: listaTiposUsuarios) {
            TipoUsuario tipos = new TipoUsuario(tipoUsuarioModel.getId(), tipoUsuarioModel.getNomeTipoUsuario());
            listaRetorno.add(tipos);
        }

        return listaRetorno;
    }

    @Override
    public TipoUsuario buscarTipoUsuarioPorId(int id) {
        Optional<TipoUsuarioModel> optionalTipoUsuario = repository.findById(id);
        TipoUsuarioModel tipoUsuario = new TipoUsuarioModel();

        if (optionalTipoUsuario.isPresent()) {
            tipoUsuario = optionalTipoUsuario.get();
        } else {
            throw new TipoUsuarioInexistenteException("Tipo de Usuário não encontrado.");
        }

        return new TipoUsuario(tipoUsuario.getId(), tipoUsuario.getNomeTipoUsuario());
    }

    @Override
    public TipoUsuario incluirTipoUsuario(TipoUsuario tipoUsuario) {
        TipoUsuarioModel novoTipoUsuario = new TipoUsuarioModel();
        novoTipoUsuario.setId(tipoUsuario.getId());
        novoTipoUsuario.setNomeTipoUsuario(tipoUsuario.getNomeTipoUsuario());

        TipoUsuarioModel usuarioModel = repository.save(novoTipoUsuario);

        return new TipoUsuario(usuarioModel.getId(), usuarioModel.getNomeTipoUsuario());
    }

    @Override
    public TipoUsuario alterarTipoUsuario(TipoUsuario tipoUsuario) {

        buscarTipoUsuarioPorId(tipoUsuario.getId());
         return this.incluirTipoUsuario(tipoUsuario);
    }

    @Override
    public void deletarTipoUsuario(int id) {
        repository.deleteById(id);
    }
    
}
