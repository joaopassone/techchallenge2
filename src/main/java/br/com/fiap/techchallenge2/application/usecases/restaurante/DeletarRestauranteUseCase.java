package br.com.fiap.techchallenge2.application.usecases.restaurante;

import br.com.fiap.techchallenge2.domain.gateways.IRestauranteGateway;

public class DeletarRestauranteUseCase {
    
    IRestauranteGateway restauranteGateway;

    public DeletarRestauranteUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static DeletarRestauranteUseCase create(IRestauranteGateway restauranteGateway) {
        return new DeletarRestauranteUseCase(restauranteGateway);
    }

    public void run(int id) {
        restauranteGateway.deletarRestaurante(id);
    }
}
