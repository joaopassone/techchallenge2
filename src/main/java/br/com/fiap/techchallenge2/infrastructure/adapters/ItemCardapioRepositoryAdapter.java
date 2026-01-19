package br.com.fiap.techchallenge2.infrastructure.adapters;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import br.com.fiap.techchallenge2.domain.entities.ItemCardapio;
import br.com.fiap.techchallenge2.domain.exceptions.ItemCardapioInexistenteException;
import br.com.fiap.techchallenge2.domain.gateways.IItemCardapioGateway;
import br.com.fiap.techchallenge2.domain.repositories.ItemCardapioRepository;
import br.com.fiap.techchallenge2.infrastructure.models.ItemCardapioModel;

public class ItemCardapioRepositoryAdapter implements IItemCardapioGateway {
    
    ItemCardapioRepository repository;

    public ItemCardapioRepositoryAdapter(ItemCardapioRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ItemCardapio> buscarTodosItensCardapio() {
        List<ItemCardapioModel> listaItensCardapio = repository.findAll();
        List<ItemCardapio> listaRetorno = new ArrayList<>();

        for (ItemCardapioModel itemCardapioModel: listaItensCardapio) {
            ItemCardapio itens = new ItemCardapio(
                itemCardapioModel.getId(),
                itemCardapioModel.getNome(),
                itemCardapioModel.getDescricao(),
                itemCardapioModel.getPreco(),
                String.valueOf(itemCardapioModel.getDisponibilidadeApenasRestaurante()),
                itemCardapioModel.getFoto()
            );

            listaRetorno.add(itens);
        }

        return listaRetorno;
    }

    @Override
    public ItemCardapio buscarItemCardapioPorId(int id) {
        Optional<ItemCardapioModel> optionalItemCardapio = repository.findById(id);
        ItemCardapioModel itemCardapio = new ItemCardapioModel();

        if (optionalItemCardapio.isPresent()) {
            itemCardapio = optionalItemCardapio.get();
        } else {
            throw new ItemCardapioInexistenteException("Item do cardápio não encontrado.");
        }

        return new ItemCardapio(
                itemCardapio.getId(),
                itemCardapio.getNome(),
                itemCardapio.getDescricao(),
                itemCardapio.getPreco(),
                String.valueOf(itemCardapio.getDisponibilidadeApenasRestaurante()),
                itemCardapio.getFoto()
            );
    }

    @Override
    public ItemCardapio incluirItemCardapio(ItemCardapio itemCardapio) {
        ItemCardapioModel novoItemCardapio = new ItemCardapioModel();
        novoItemCardapio.setId(itemCardapio.getId());
        novoItemCardapio.setNome(itemCardapio.getNome());
        novoItemCardapio.setDescricao(itemCardapio.getDescricao());
        novoItemCardapio.setPreco(itemCardapio.getPreco());
        novoItemCardapio.setDisponibilidadeApenasRestaurante(itemCardapio.getDisponibilidadeApenasRestaurante().charAt(0));
        novoItemCardapio.setFoto(itemCardapio.getFoto());

        ItemCardapioModel itemCardapioModel = repository.save(novoItemCardapio);

         return new ItemCardapio(
                itemCardapioModel.getId(),
                itemCardapioModel.getNome(),
                itemCardapioModel.getDescricao(),
                itemCardapioModel.getPreco(),
                String.valueOf(itemCardapioModel.getDisponibilidadeApenasRestaurante()),
                itemCardapioModel.getFoto()
            );
    }

    @Override
    public ItemCardapio alterarItemCardapio(ItemCardapio itemCardapio) {

        buscarItemCardapioPorId(itemCardapio.getId());
        return this.incluirItemCardapio(itemCardapio);
    }

    @Override
    public void deletarItemCardapio(int id) {
        repository.deleteById(id);
    }
}
