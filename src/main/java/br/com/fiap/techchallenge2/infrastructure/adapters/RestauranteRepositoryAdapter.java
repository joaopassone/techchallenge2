package br.com.fiap.techchallenge2.infrastructure.adapters;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.com.fiap.techchallenge2.domain.entities.Restaurante;
import br.com.fiap.techchallenge2.domain.exceptions.RestauranteInexistenteException;
import br.com.fiap.techchallenge2.domain.exceptions.UsuarioInexistenteException;
import br.com.fiap.techchallenge2.domain.exceptions.UsuarioNaoDonoRestauranteException;
import br.com.fiap.techchallenge2.domain.gateways.IRestauranteGateway;
import br.com.fiap.techchallenge2.domain.repositories.RestauranteRepository;
import br.com.fiap.techchallenge2.domain.repositories.UsuarioRepository;
import br.com.fiap.techchallenge2.infrastructure.models.RestauranteModel;
import br.com.fiap.techchallenge2.infrastructure.models.UsuarioModel;

public class RestauranteRepositoryAdapter implements IRestauranteGateway {

    RestauranteRepository repository;
    UsuarioRepository usuarioRepository;

    public RestauranteRepositoryAdapter(RestauranteRepository repository, UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public List<Restaurante> buscarTodosRestaurantes() {
        List<RestauranteModel> listaRestaurantes = repository.findAll();
        List<Restaurante> listaRetorno = new ArrayList<>();

        for (RestauranteModel restauranteModel: listaRestaurantes) {
            Restaurante restaurante = new Restaurante(
                restauranteModel.getId(),
                restauranteModel.getNome(),
                restauranteModel.getEndereco(),
                restauranteModel.getTipoCozinha(),
                restauranteModel.getHorarioFuncionamento(),
                restauranteModel.getDonoRestaurante().getId()
            );
            
            listaRetorno.add(restaurante);
        }

        return listaRetorno;
    }

    @Override
    public Restaurante buscarRestaurantePorId(int id) {
        Optional<RestauranteModel> optionalRestaurante = repository.findById(id);
        RestauranteModel restauranteModel = new RestauranteModel();

        if (optionalRestaurante.isPresent()) {
            restauranteModel = optionalRestaurante.get();
        } else {
            throw new RestauranteInexistenteException("Restaurante não encontrado.");
        }

        return new Restaurante(
                restauranteModel.getId(),
                restauranteModel.getNome(),
                restauranteModel.getEndereco(),
                restauranteModel.getTipoCozinha(),
                restauranteModel.getHorarioFuncionamento(),
                restauranteModel.getDonoRestaurante().getId()
            );
    }

    @Override
    public Restaurante incluirRestaurante(Restaurante restaurante) {

        Optional<UsuarioModel> usuario = usuarioRepository.findById(restaurante.getDonoRestaurante());

        if (usuario.isEmpty()) {
            throw new UsuarioInexistenteException("Dono de restaurante inexistente.");
        }

        if (usuario.get().getTipoUsuario().getId() != 1) {
            throw new UsuarioNaoDonoRestauranteException("O usuário não é um dono de restaurante.");
        }

        RestauranteModel novoRestaurante = new RestauranteModel();
        novoRestaurante.setId(restaurante.getId());
        novoRestaurante.setNome(restaurante.getNome());
        novoRestaurante.setEndereco(restaurante.getEndereco());
        novoRestaurante.setTipoCozinha(restaurante.getTipoCozinha());
        novoRestaurante.setHorarioFuncionamento(restaurante.getHorarioFuncionamento());
        novoRestaurante.setDonoRestaurante(usuario.get());

        RestauranteModel restauranteModel = repository.save(novoRestaurante);

        return new Restaurante(
                restauranteModel.getId(),
                restauranteModel.getNome(),
                restauranteModel.getEndereco(),
                restauranteModel.getTipoCozinha(),
                restauranteModel.getHorarioFuncionamento(),
                restauranteModel.getDonoRestaurante().getId()
            );
    }

    @Override
    public Restaurante alterarRestaurante(Restaurante restaurante) {

        buscarRestaurantePorId(restaurante.getId());
        return this.incluirRestaurante(restaurante);
    }

    @Override
    public void deletarRestaurante(int id) {
        repository.deleteById(id);
    }
    
}
