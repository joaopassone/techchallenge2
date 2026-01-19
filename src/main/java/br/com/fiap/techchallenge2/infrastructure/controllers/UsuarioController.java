package br.com.fiap.techchallenge2.infrastructure.controllers;

import java.util.List;
import java.util.UUID;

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

import br.com.fiap.techchallenge2.application.dtos.usuario.AlterarUsuarioDTO;
import br.com.fiap.techchallenge2.application.dtos.usuario.NovoUsuarioDTO;
import br.com.fiap.techchallenge2.application.usecases.usuario.AlterarUsuarioUseCase;
import br.com.fiap.techchallenge2.application.usecases.usuario.BuscarTodosUsuariosUseCase;
import br.com.fiap.techchallenge2.application.usecases.usuario.BuscarUsuarioPorIdUseCase;
import br.com.fiap.techchallenge2.application.usecases.usuario.CadastrarUsuarioUseCase;
import br.com.fiap.techchallenge2.application.usecases.usuario.DeletarUsuarioUseCase;
import br.com.fiap.techchallenge2.domain.entities.Usuario;
import br.com.fiap.techchallenge2.domain.gateways.IUsuarioGateway;
import br.com.fiap.techchallenge2.domain.repositories.TipoUsuarioRepository;
import br.com.fiap.techchallenge2.domain.repositories.UsuarioRepository;
import br.com.fiap.techchallenge2.infrastructure.adapters.UsuarioRepositoryAdapter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("v1/usuarios")
@Tag(name = "Usuário", description = "Endpoints para operações de CRUD em usuários.")
public class UsuarioController {

    UsuarioRepository repository;
    TipoUsuarioRepository tipoUsuarioRepository;

    public UsuarioController(UsuarioRepository repository, TipoUsuarioRepository tipoUsuarioRepository) {
        this.repository = repository;
        this.tipoUsuarioRepository = tipoUsuarioRepository;
    }

    @GetMapping()
    public ResponseEntity<List<Usuario>> buscarTodosUsuarios() {
        IUsuarioGateway gateway = new UsuarioRepositoryAdapter(repository, tipoUsuarioRepository);
        BuscarTodosUsuariosUseCase useCase = BuscarTodosUsuariosUseCase.create(gateway);
        List<Usuario> listaUsuarios = useCase.run();
        
        return ResponseEntity.ok(listaUsuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Usuario> buscarUsuarioPorId(
        @PathVariable UUID id
    ) {
        IUsuarioGateway gateway = new UsuarioRepositoryAdapter(repository, tipoUsuarioRepository);
        BuscarUsuarioPorIdUseCase useCase = BuscarUsuarioPorIdUseCase.create(gateway);
        Usuario usuario = useCase.run(id);
        
        return ResponseEntity.ok(usuario);
    }

    @PostMapping()
    public ResponseEntity<Usuario> cadastrarUsuario(
        @Valid @RequestBody NovoUsuarioDTO usuario
    ) {
        IUsuarioGateway gateway = new UsuarioRepositoryAdapter(repository, tipoUsuarioRepository);
        CadastrarUsuarioUseCase useCase = CadastrarUsuarioUseCase.create(gateway);
        Usuario usuarioSalvo = useCase.run(usuario);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioSalvo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Usuario> alterarUsuario(
        @PathVariable UUID id,
        @Valid @RequestBody AlterarUsuarioDTO usuario
    ) {
        IUsuarioGateway gateway = new UsuarioRepositoryAdapter(repository, tipoUsuarioRepository);
        AlterarUsuarioUseCase useCase = AlterarUsuarioUseCase.create(gateway);
        Usuario usuarioAlterado = useCase.run(id, usuario);
        
        return ResponseEntity.ok(usuarioAlterado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(
        @PathVariable UUID id
    ) {
        IUsuarioGateway gateway = new UsuarioRepositoryAdapter(repository, tipoUsuarioRepository);
        DeletarUsuarioUseCase useCase = DeletarUsuarioUseCase.create(gateway);
        useCase.run(id);
        
        return ResponseEntity.ok().build();
    }
}
