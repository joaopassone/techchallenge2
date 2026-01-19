package br.com.fiap.techchallenge2.infrastructure.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.fiap.techchallenge2.application.dtos.tipoUsuario.AlterarTipoUsuarioDTO;
import br.com.fiap.techchallenge2.application.dtos.tipoUsuario.NovoTipoUsuarioDTO;
import jakarta.transaction.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureMockMvc
@Transactional
public class TipoUsuarioControllerTests {
    
    @Autowired
    private MockMvc mvc;

    @Test
    public void testBuscarTodosTiposUsuario() throws Exception {
  
        this.mvc.perform(get("/v1/tipos_usuario")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    public void testBuscarTipoUsuarioExistentePorId() throws Exception {
       
        this.mvc.perform(get("/v1/tipos_usuario/1")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nomeTipoUsuario", is("Dono de Restaurante")));
    }

    @Test
    public void testBuscarTipoUsuarioInexistentePorId() throws Exception {
     
        this.mvc.perform(get("/v1/tipos_usuario/4")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    public void testCadastrarTipoUsuario() throws Exception {

        NovoTipoUsuarioDTO novoTipoUsuario = new NovoTipoUsuarioDTO("Admin");

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoTipoUsuario);
        
        this.mvc.perform(post("/v1/tipos_usuario")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nomeTipoUsuario", is("Admin")));
    }

    @Test
    public void testCadastrarTipoUsuarioCamposFaltantes() throws Exception {

        NovoTipoUsuarioDTO novoTipoUsuario = new NovoTipoUsuarioDTO("");

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoTipoUsuario);
        
        this.mvc.perform(post("/v1/tipos_usuario")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(1)));
    }

    @Test
    public void testAlterarTipoUsuario() throws Exception {

        AlterarTipoUsuarioDTO tipoUsuario = new AlterarTipoUsuarioDTO("Cliente Premium");

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(tipoUsuario);
        
        this.mvc.perform(put("/v1/tipos_usuario/2")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nomeTipoUsuario", is("Cliente Premium")));
    }

    @Test
    public void testAlterarTipoUsuarioCamposFaltantes() throws Exception {

        AlterarTipoUsuarioDTO tipoUsuario = new AlterarTipoUsuarioDTO("");

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(tipoUsuario);
        
        this.mvc.perform(put("/v1/tipos_usuario/1")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(1)));
    }

    @Test
    public void testDeletarTipoUsuario() throws Exception {
        
        this.mvc.perform(delete("/v1/tipos_usuario/2")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk());
    }

}
