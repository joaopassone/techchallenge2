package br.com.fiap.techchallenge2.domain.gateways;

import java.util.List;

import br.com.fiap.techchallenge2.domain.entities.ItemCardapio;

public interface IItemCardapioGateway {
    
    List<ItemCardapio> buscarTodosItensCardapio();
    ItemCardapio buscarItemCardapioPorId(int id);
    ItemCardapio incluirItemCardapio(ItemCardapio itemCardapio);
    ItemCardapio alterarItemCardapio(ItemCardapio itemCardapio);
    void deletarItemCardapio(int id);
}
