package br.com.fiap.techchallenge2.infrastructure.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.fiap.techchallenge2.application.dtos.usuario.AlterarUsuarioDTO;
import br.com.fiap.techchallenge2.application.dtos.usuario.NovoUsuarioDTO;
import jakarta.transaction.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureMockMvc
@Transactional
public class UsuarioControllerTests {

    @Autowired
    private MockMvc mvc;

    @Test
    public void testBuscarTodosUsuarios() throws Exception {
  
        this.mvc.perform(get("/v1/usuarios")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    public void testBuscarUsuarioExistentePorId() throws Exception {

        UUID uuid = UUID.fromString("3ec68a6b-f5ea-4985-b7b8-6ab86fe754ec");
        
        this.mvc.perform(get("/v1/usuarios/" + uuid)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome", is("Joao")));
    }

    @Test
    public void testBuscarUsuarioInexistentePorId() throws Exception {

        UUID uuid = UUID.fromString("3ec68a6b-f5ea-4985-b7b8-6ab86fe754ab");
        
        this.mvc.perform(get("/v1/usuarios/" + uuid)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    public void testCadastrarUsuario() throws Exception {

        NovoUsuarioDTO novoUsuario = new NovoUsuarioDTO("Felipe", "felipe@email.com", 1);

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoUsuario);
        
        this.mvc.perform(post("/v1/usuarios")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome", is("Felipe")))
            .andExpect(jsonPath("$.email", is("felipe@email.com")))
            .andExpect(jsonPath("$.tipoUsuario", is(1)));
    }

    @Test
    public void testCadastrarUsuarioTipoInexistente() throws Exception {

        NovoUsuarioDTO novoUsuario = new NovoUsuarioDTO("Felipe", "felipe@email.com", 3);

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoUsuario);
        
        this.mvc.perform(post("/v1/usuarios")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message", is("Tipo de usuário inexistente.")));
    }

    @Test
    public void testCadastrarUsuarioCamposFaltantes() throws Exception {

        NovoUsuarioDTO novoUsuario = new NovoUsuarioDTO("", "", 0);

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoUsuario);
        
        this.mvc.perform(post("/v1/usuarios")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(2)));
    }

    @Test
    public void testCadastrarUsuarioEmailExistente() throws Exception {

        NovoUsuarioDTO novoUsuario = new NovoUsuarioDTO("Felipe", "joao@example.com", 3);

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoUsuario);
        
        this.mvc.perform(post("/v1/usuarios")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message", is("Este email já está cadastrado!")));
    }

    @Test
    public void testAlterarUsuario() throws Exception {

        AlterarUsuarioDTO usuario = new AlterarUsuarioDTO("Joao Antonio", "joao@email.com", 1);

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(usuario);

        UUID uuid = UUID.fromString("3ec68a6b-f5ea-4985-b7b8-6ab86fe754ec");
        
        this.mvc.perform(put("/v1/usuarios/" + uuid)
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome", is("Joao Antonio")))
            .andExpect(jsonPath("$.email", is("joao@email.com")));
    }

    @Test
    public void testAlterarUsuarioCamposFaltantes() throws Exception {

        AlterarUsuarioDTO usuario = new AlterarUsuarioDTO("", "", 1);

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(usuario);

        UUID uuid = UUID.fromString("3ec68a6b-f5ea-4985-b7b8-6ab86fe754ec");
        
        this.mvc.perform(put("/v1/usuarios/" + uuid)
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(2)));
    }

    @Test
    public void testAlterarUsuarioTipoInexistente() throws Exception {

        AlterarUsuarioDTO usuario = new AlterarUsuarioDTO("Joao Antonio", "joao@example.com", 3);

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(usuario);

        UUID uuid = UUID.fromString("3ec68a6b-f5ea-4985-b7b8-6ab86fe754ec");
        
        this.mvc.perform(put("/v1/usuarios/" + uuid)
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message", is("Tipo de usuário inexistente.")));
    }

    @Test
    public void testDeletarUsuario() throws Exception {

        UUID uuid = UUID.fromString("3ec68a6b-f5ea-4985-b7b8-6ab86fe754ec");
        
        this.mvc.perform(delete("/v1/usuarios/" + uuid)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk());
    }

}
