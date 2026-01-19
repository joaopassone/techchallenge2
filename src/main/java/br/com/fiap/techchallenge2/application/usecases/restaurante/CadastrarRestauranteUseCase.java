package br.com.fiap.techchallenge2.application.usecases.restaurante;

import java.util.UUID;

import br.com.fiap.techchallenge2.application.dtos.restaurante.NovoRestauranteDTO;
import br.com.fiap.techchallenge2.domain.entities.Restaurante;
import br.com.fiap.techchallenge2.domain.gateways.IRestauranteGateway;

public class CadastrarRestauranteUseCase {

    IRestauranteGateway restauranteGateway;

    public CadastrarRestauranteUseCase(IRestauranteGateway restauranteGateway) {
        this.restauranteGateway = restauranteGateway;
    }

    public static CadastrarRestauranteUseCase create(IRestauranteGateway restauranteGateway) {
        return new CadastrarRestauranteUseCase(restauranteGateway);
    }

    public Restaurante run(NovoRestauranteDTO novoRestauranteDTO) {  
        Restaurante novoRestaurante = new Restaurante(
                novoRestauranteDTO.nome(),
                novoRestauranteDTO.endereco(),
                novoRestauranteDTO.tipoCozinha(),
                novoRestauranteDTO.horarioFuncionamento(),
                UUID.fromString(novoRestauranteDTO.donoRestaurante())
            );

        return restauranteGateway.incluirRestaurante(novoRestaurante);
    }
}
