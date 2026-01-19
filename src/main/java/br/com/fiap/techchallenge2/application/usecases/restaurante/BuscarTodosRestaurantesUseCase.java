package br.com.fiap.techchallenge2.application.usecases.restaurante;

import java.util.List;

import br.com.fiap.techchallenge2.domain.entities.Restaurante;
import br.com.fiap.techchallenge2.domain.gateways.IRestauranteGateway;

public class BuscarTodosRestaurantesUseCase {

    IRestauranteGateway restauranteGateway;

    public BuscarTodosRestaurantesUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static BuscarTodosRestaurantesUseCase create(IRestauranteGateway restauranteGateway) {
        return new BuscarTodosRestaurantesUseCase(restauranteGateway);
    }

    public List<Restaurante> run() {
        return restauranteGateway.buscarTodosRestaurantes();
    }
}
