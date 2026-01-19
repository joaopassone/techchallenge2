package br.com.fiap.techchallenge2.application.usecases.itemCardapio;

import br.com.fiap.techchallenge2.application.dtos.itemCardapio.NovoItemCardapioDTO;
import br.com.fiap.techchallenge2.domain.entities.ItemCardapio;
import br.com.fiap.techchallenge2.domain.gateways.IItemCardapioGateway;

public class CadastrarItemCardapioUseCase {

    IItemCardapioGateway itemCardapioGateway;

    public CadastrarItemCardapioUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static CadastrarItemCardapioUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new CadastrarItemCardapioUseCase(itemCardapioGateway);
    }

    public ItemCardapio run(NovoItemCardapioDTO novoItemCardapioDTO) {  
        ItemCardapio novoItemCardapio = new ItemCardapio(
                novoItemCardapioDTO.nome(),
                novoItemCardapioDTO.descricao(),
                novoItemCardapioDTO.preco(),
                novoItemCardapioDTO.disponibilidadeApenasRestaurante(),
                novoItemCardapioDTO.foto()
            );

        return itemCardapioGateway.incluirItemCardapio(novoItemCardapio);
    }
}
