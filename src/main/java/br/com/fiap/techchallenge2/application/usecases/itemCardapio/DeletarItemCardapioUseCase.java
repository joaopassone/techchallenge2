package br.com.fiap.techchallenge2.application.usecases.itemCardapio;

import br.com.fiap.techchallenge2.domain.gateways.IItemCardapioGateway;

public class DeletarItemCardapioUseCase {
    
    IItemCardapioGateway itemCardapioGateway;

    public DeletarItemCardapioUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static DeletarItemCardapioUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new DeletarItemCardapioUseCase(itemCardapioGateway);
    }

    public void run(int id) {
        itemCardapioGateway.deletarItemCardapio(id);
    }
}
