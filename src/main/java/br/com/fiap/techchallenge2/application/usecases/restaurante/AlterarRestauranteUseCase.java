package br.com.fiap.techchallenge2.application.usecases.restaurante;

import java.util.UUID;

import br.com.fiap.techchallenge2.application.dtos.restaurante.AlterarRestauranteDTO;
import br.com.fiap.techchallenge2.domain.entities.Restaurante;
import br.com.fiap.techchallenge2.domain.gateways.IRestauranteGateway;

public class AlterarRestauranteUseCase {
    
    IRestauranteGateway restauranteGateway;

    public AlterarRestauranteUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static AlterarRestauranteUseCase create(IRestauranteGateway restauranteGateway) {
        return new AlterarRestauranteUseCase(restauranteGateway);
    }

    public Restaurante run(int id, AlterarRestauranteDTO restauranteDTO) {

        Restaurante restaurante = new Restaurante(
                id,
                restauranteDTO.nome(),
                restauranteDTO.endereco(),
                restauranteDTO.tipoCozinha(),
                restauranteDTO.horarioFuncionamento(),
                UUID.fromString(restauranteDTO.donoRestaurante())
            );

        return restauranteGateway.alterarRestaurante(restaurante);
    }
}
