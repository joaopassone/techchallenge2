package br.com.fiap.techchallenge2.application.usecases.itemCardapio;

import br.com.fiap.techchallenge2.application.dtos.itemCardapio.AlterarItemCardapioDTO;
import br.com.fiap.techchallenge2.domain.entities.ItemCardapio;
import br.com.fiap.techchallenge2.domain.gateways.IItemCardapioGateway;

public class AlterarItemCardapioUseCase {
    
    IItemCardapioGateway itemCardapioGateway;

    public AlterarItemCardapioUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static AlterarItemCardapioUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new AlterarItemCardapioUseCase(itemCardapioGateway);
    }

    public ItemCardapio run(int id, AlterarItemCardapioDTO itemCardapioDTO) {

        ItemCardapio itemCardapio = new ItemCardapio(
                id,
                itemCardapioDTO.nome(),
                itemCardapioDTO.descricao(),
                itemCardapioDTO.preco(),
                itemCardapioDTO.disponibilidadeApenasRestaurante(),
                itemCardapioDTO.foto()
            );

        return itemCardapioGateway.alterarItemCardapio(itemCardapio);
    }
}
