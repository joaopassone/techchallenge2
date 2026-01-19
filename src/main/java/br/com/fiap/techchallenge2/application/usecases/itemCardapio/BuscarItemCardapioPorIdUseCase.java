package br.com.fiap.techchallenge2.application.usecases.itemCardapio;

import br.com.fiap.techchallenge2.domain.entities.ItemCardapio;
import br.com.fiap.techchallenge2.domain.gateways.IItemCardapioGateway;

public class BuscarItemCardapioPorIdUseCase {
    
    IItemCardapioGateway itemCardapioGateway;

    public BuscarItemCardapioPorIdUseCase(IItemCardapioGateway itemCardapioGateway) {
        this.itemCardapioGateway = itemCardapioGateway;
    }

    public static BuscarItemCardapioPorIdUseCase create(IItemCardapioGateway itemCardapioGateway) {
        return new BuscarItemCardapioPorIdUseCase(itemCardapioGateway);
    }

    public ItemCardapio run(int id) {
        return itemCardapioGateway.buscarItemCardapioPorId(id);
    }
}
