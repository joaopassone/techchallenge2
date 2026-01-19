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

import br.com.fiap.techchallenge2.application.dtos.tipoUsuario.AlterarTipoUsuarioDTO;
import br.com.fiap.techchallenge2.application.dtos.tipoUsuario.NovoTipoUsuarioDTO;
import br.com.fiap.techchallenge2.application.usecases.tipoUsuario.AlterarTipoUsuarioUseCase;
import br.com.fiap.techchallenge2.application.usecases.tipoUsuario.BuscarTodosTiposUsuariosUseCase;
import br.com.fiap.techchallenge2.application.usecases.tipoUsuario.BuscarTipoUsuarioPorIdUseCase;
import br.com.fiap.techchallenge2.application.usecases.tipoUsuario.CadastrarTipoUsuarioUseCase;
import br.com.fiap.techchallenge2.application.usecases.tipoUsuario.DeletarTipoUsuarioUseCase;
import br.com.fiap.techchallenge2.domain.entities.TipoUsuario;
import br.com.fiap.techchallenge2.domain.gateways.ITipoUsuarioGateway;
import br.com.fiap.techchallenge2.domain.repositories.TipoUsuarioRepository;
import br.com.fiap.techchallenge2.infrastructure.adapters.TipoUsuarioRepositoryAdapter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("v1/tipos_usuario")
@Tag(name = "Tipo de Usuário", description = "Endpoints para operações de CRUD em tipos de usuário.")
public class TipoUsuarioController {

    TipoUsuarioRepository repository;

    public TipoUsuarioController(TipoUsuarioRepository repository) {
        this.repository = repository;
    }

    @GetMapping()
    public ResponseEntity<List<TipoUsuario>> buscarTodosTipoUsuarios() {
        ITipoUsuarioGateway gateway = new TipoUsuarioRepositoryAdapter(repository);
        BuscarTodosTiposUsuariosUseCase useCase = BuscarTodosTiposUsuariosUseCase.create(gateway);
        List<TipoUsuario> listaTiposUsuario = useCase.run();
        
        return ResponseEntity.ok(listaTiposUsuario);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoUsuario> buscarTipoUsuarioPorId(
        @PathVariable int id
    ) {
        ITipoUsuarioGateway gateway = new TipoUsuarioRepositoryAdapter(repository);
        BuscarTipoUsuarioPorIdUseCase useCase = BuscarTipoUsuarioPorIdUseCase.create(gateway);
        TipoUsuario tipoUsuario = useCase.run(id);
        
        return ResponseEntity.ok(tipoUsuario);
    }

    @PostMapping()
    public ResponseEntity<TipoUsuario> cadastrarTipoUsuario(
        @Valid @RequestBody NovoTipoUsuarioDTO tipoUsuario
    ) {
        ITipoUsuarioGateway gateway = new TipoUsuarioRepositoryAdapter(repository);
        CadastrarTipoUsuarioUseCase useCase = CadastrarTipoUsuarioUseCase.create(gateway);
        TipoUsuario tipoUsuarioSalvo = useCase.run(tipoUsuario);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(tipoUsuarioSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoUsuario> alterarTipoUsuario(
        @PathVariable int id,
        @Valid @RequestBody AlterarTipoUsuarioDTO tipoUsuario
    ) {
        ITipoUsuarioGateway gateway = new TipoUsuarioRepositoryAdapter(repository);
        AlterarTipoUsuarioUseCase useCase = AlterarTipoUsuarioUseCase.create(gateway);
        TipoUsuario tipoUsuarioAlterado = useCase.run(id, tipoUsuario);
        
        return ResponseEntity.ok(tipoUsuarioAlterado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTipoUsuario(
        @PathVariable int id
    ) {
        ITipoUsuarioGateway gateway = new TipoUsuarioRepositoryAdapter(repository);
        DeletarTipoUsuarioUseCase useCase = DeletarTipoUsuarioUseCase.create(gateway);
        useCase.run(id);
        
        return ResponseEntity.ok().build();
    }
}
