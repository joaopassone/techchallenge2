package br.com.fiap.techchallenge2.domain.gateways;

import java.util.List;

import br.com.fiap.techchallenge2.domain.entities.Restaurante;

public interface IRestauranteGateway {
    
    List<Restaurante> buscarTodosRestaurantes();
    Restaurante buscarRestaurantePorId(int id);
    Restaurante incluirRestaurante(Restaurante restaurante);
    Restaurante alterarRestaurante(Restaurante restaurante);
    void deletarRestaurante(int id);
}
