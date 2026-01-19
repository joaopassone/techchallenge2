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

import br.com.fiap.techchallenge2.application.dtos.restaurante.AlterarRestauranteDTO;
import br.com.fiap.techchallenge2.application.dtos.restaurante.NovoRestauranteDTO;
import br.com.fiap.techchallenge2.application.usecases.restaurante.AlterarRestauranteUseCase;
import br.com.fiap.techchallenge2.application.usecases.restaurante.BuscarRestaurantePorIdUseCase;
import br.com.fiap.techchallenge2.application.usecases.restaurante.BuscarTodosRestaurantesUseCase;
import br.com.fiap.techchallenge2.application.usecases.restaurante.CadastrarRestauranteUseCase;
import br.com.fiap.techchallenge2.application.usecases.restaurante.DeletarRestauranteUseCase;
import br.com.fiap.techchallenge2.domain.entities.Restaurante;
import br.com.fiap.techchallenge2.domain.gateways.IRestauranteGateway;
import br.com.fiap.techchallenge2.domain.repositories.RestauranteRepository;
import br.com.fiap.techchallenge2.domain.repositories.UsuarioRepository;
import br.com.fiap.techchallenge2.infrastructure.adapters.RestauranteRepositoryAdapter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("v1/restaurantes")
@Tag(name = "Restaurante", description = "Endpoints para operações de CRUD em restaurantes.")
public class RestauranteController {

    RestauranteRepository repository;
    UsuarioRepository usuarioRepository;

    public RestauranteController(RestauranteRepository repository, UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping()
    public ResponseEntity<List<Restaurante>> buscarTodosRestaurantes() {
        IRestauranteGateway gateway = new RestauranteRepositoryAdapter(repository, usuarioRepository);
        BuscarTodosRestaurantesUseCase useCase = BuscarTodosRestaurantesUseCase.create(gateway);
        List<Restaurante> listaRestaurante = useCase.run();
        
        return ResponseEntity.ok(listaRestaurante);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurante> buscarRestaurantePorId(
        @PathVariable int id
    ) {
        IRestauranteGateway gateway = new RestauranteRepositoryAdapter(repository, usuarioRepository);
        BuscarRestaurantePorIdUseCase useCase = BuscarRestaurantePorIdUseCase.create(gateway);
        Restaurante restaurante = useCase.run(id);
        
        return ResponseEntity.ok(restaurante);
    }

    @PostMapping()
    public ResponseEntity<Restaurante> cadastrarRestaurante(
        @Valid @RequestBody NovoRestauranteDTO restaurante
    ) {
        IRestauranteGateway gateway = new RestauranteRepositoryAdapter(repository, usuarioRepository);
        CadastrarRestauranteUseCase useCase = CadastrarRestauranteUseCase.create(gateway);
        Restaurante restauranteSalvo = useCase.run(restaurante);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(restauranteSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Restaurante> alterarRestaurante(
        @PathVariable int id,
        @Valid @RequestBody AlterarRestauranteDTO restaurante
    ) {
        IRestauranteGateway gateway = new RestauranteRepositoryAdapter(repository, usuarioRepository);
        AlterarRestauranteUseCase useCase = AlterarRestauranteUseCase.create(gateway);
        Restaurante restauranteAlterado = useCase.run(id, restaurante);
        
        return ResponseEntity.ok(restauranteAlterado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarRestaurante(
        @PathVariable int id
    ) {
        IRestauranteGateway gateway = new RestauranteRepositoryAdapter(repository, usuarioRepository);
        DeletarRestauranteUseCase useCase = DeletarRestauranteUseCase.create(gateway);
        useCase.run(id);
        
        return ResponseEntity.ok().build();
    }
}
