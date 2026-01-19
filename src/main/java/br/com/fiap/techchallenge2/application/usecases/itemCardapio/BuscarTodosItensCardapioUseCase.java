package br.com.fiap.techchallenge2.application.usecases.itemCardapio;

import java.util.List;

import br.com.fiap.techchallenge2.domain.entities.ItemCardapio;
import br.com.fiap.techchallenge2.domain.gateways.IItemCardapioGateway;

public class BuscarTodosItensCardapioUseCase {

    IItemCardapioGateway itemCardapioGateway;

    public BuscarTodosItensCardapioUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static BuscarTodosItensCardapioUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new BuscarTodosItensCardapioUseCase(itemCardapioGateway);
    }

    public List<ItemCardapio> run() {
        return itemCardapioGateway.buscarTodosItensCardapio();
    }
}
