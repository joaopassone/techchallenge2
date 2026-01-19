package br.com.fiap.techchallenge2.application.usecases.restaurante;

import br.com.fiap.techchallenge2.domain.entities.Restaurante;
import br.com.fiap.techchallenge2.domain.gateways.IRestauranteGateway;

public class BuscarRestaurantePorIdUseCase {
    
    IRestauranteGateway restauranteGateway;

    public BuscarRestaurantePorIdUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static BuscarRestaurantePorIdUseCase create(IRestauranteGateway restauranteGateway) {
        return new BuscarRestaurantePorIdUseCase(restauranteGateway);
    }

    public Restaurante run(int id) {
        return restauranteGateway.buscarRestaurantePorId(id);
    }
}
