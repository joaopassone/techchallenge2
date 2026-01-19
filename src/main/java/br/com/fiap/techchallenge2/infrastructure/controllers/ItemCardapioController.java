package br.com.fiap.techchallenge2.infrastructure.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.fiap.techchallenge2.application.dtos.itemCardapio.AlterarItemCardapioDTO;
import br.com.fiap.techchallenge2.application.dtos.itemCardapio.NovoItemCardapioDTO;
import br.com.fiap.techchallenge2.application.usecases.itemCardapio.AlterarItemCardapioUseCase;
import br.com.fiap.techchallenge2.application.usecases.itemCardapio.BuscarItemCardapioPorIdUseCase;
import br.com.fiap.techchallenge2.application.usecases.itemCardapio.BuscarTodosItensCardapioUseCase;
import br.com.fiap.techchallenge2.application.usecases.itemCardapio.CadastrarItemCardapioUseCase;
import br.com.fiap.techchallenge2.application.usecases.itemCardapio.DeletarItemCardapioUseCase;
import br.com.fiap.techchallenge2.domain.entities.ItemCardapio;
import br.com.fiap.techchallenge2.domain.gateways.IItemCardapioGateway;
import br.com.fiap.techchallenge2.domain.repositories.ItemCardapioRepository;
import br.com.fiap.techchallenge2.infrastructure.adapters.ItemCardapioRepositoryAdapter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("v1/itens_cardapio")
@Tag(name = "Itens de Cardápio", description = "Endpoints para operações de CRUD em itens de cardápio.")
public class ItemCardapioController {
    
    ItemCardapioRepository repository;

    public ItemCardapioController(ItemCardapioRepository repository) {
        this.repository = repository;
    }

    @GetMapping()
    public ResponseEntity<List<ItemCardapio>> buscarTodosItensCardapio() {
        IItemCardapioGateway gateway = new ItemCardapioRepositoryAdapter(repository);
        BuscarTodosItensCardapioUseCase useCase = BuscarTodosItensCardapioUseCase.create(gateway);
        List<ItemCardapio> listaItensCardapio = useCase.run();
        
        return ResponseEntity.ok(listaItensCardapio);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemCardapio> buscarItemCardapioPorId(
        @PathVariable int id
    ) {
        IItemCardapioGateway gateway = new ItemCardapioRepositoryAdapter(repository);
        BuscarItemCardapioPorIdUseCase useCase = BuscarItemCardapioPorIdUseCase.create(gateway);
        ItemCardapio itemCardapio = useCase.run(id);
        
        return ResponseEntity.ok(itemCardapio);
    }

    @PostMapping()
    public ResponseEntity<ItemCardapio> cadastrarItemCardapio(
        @Valid @RequestBody NovoItemCardapioDTO itemCardapio
    ) {
        IItemCardapioGateway gateway = new ItemCardapioRepositoryAdapter(repository);
        CadastrarItemCardapioUseCase useCase = CadastrarItemCardapioUseCase.create(gateway);
        ItemCardapio itemCardapioSalvo = useCase.run(itemCardapio);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(itemCardapioSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemCardapio> alterarItemCardapio(
        @PathVariable int id,
        @Valid @RequestBody AlterarItemCardapioDTO itemCardapio
    ) {
        IItemCardapioGateway gateway = new ItemCardapioRepositoryAdapter(repository);
        AlterarItemCardapioUseCase useCase = AlterarItemCardapioUseCase.create(gateway);
        ItemCardapio itemCardapioAlterado = useCase.run(id, itemCardapio);
        
        return ResponseEntity.ok(itemCardapioAlterado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarItemCardapio(
        @PathVariable int id
    ) {
        IItemCardapioGateway gateway = new ItemCardapioRepositoryAdapter(repository);
        DeletarItemCardapioUseCase useCase = DeletarItemCardapioUseCase.create(gateway);
        useCase.run(id);
        
        return ResponseEntity.ok().build();
    }
}
