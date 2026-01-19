package br.com.fiap.techchallenge2.infrastructure.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.fiap.techchallenge2.application.dtos.restaurante.AlterarRestauranteDTO;
import br.com.fiap.techchallenge2.application.dtos.restaurante.NovoRestauranteDTO;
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
public class RestauranteControllerTests {
    
    @Autowired
    private MockMvc mvc;

    @Test
    public void testBuscarTodosRestaurantes() throws Exception {
  
        this.mvc.perform(get("/v1/restaurantes")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    public void testBuscarRestauranteExistentePorId() throws Exception {
        
        this.mvc.perform(get("/v1/restaurantes/1")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome", is("Beiruttino")));
    }

    @Test
    public void testBuscarRestauranteInexistentePorId() throws Exception {
        
        this.mvc.perform(get("/v1/restaurantes/7")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    public void testCadastrarRestaurante() throws Exception {

        NovoRestauranteDTO novoRestaurante = new NovoRestauranteDTO(
            "Bar do José",
            "Av. São Miguel, 300",
            "Mexicana",
            "Das 10h00 às 18h30",
            "3ec68a6b-f5ea-4985-b7b8-6ab86fe754ec"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoRestaurante);
        
        this.mvc.perform(post("/v1/restaurantes")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome", is("Bar do José")))
            .andExpect(jsonPath("$.tipoCozinha", is("Mexicana")));
    }

    @Test
    public void testCadastrarRestauranteUsuarioNaoDonoRestaurante() throws Exception {

        NovoRestauranteDTO novoRestaurante = new NovoRestauranteDTO(
            "Bar do José",
            "Av. São Miguel, 300",
            "Mexicana",
            "Das 10h00 às 18h30",
            "7854e526-57b1-4fc0-b887-8bbf332203cb"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoRestaurante);
        
        this.mvc.perform(post("/v1/restaurantes")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message", is("O usuário não é um dono de restaurante.")));
    }

    @Test
    public void testCadastrarRestauranteDonoRestauranteInexistente() throws Exception {

        NovoRestauranteDTO novoRestaurante = new NovoRestauranteDTO(
            "Bar do José",
            "Av. São Miguel, 300",
            "Mexicana",
            "Das 10h00 às 18h30",
            "3fa85f64-5717-4562-b3fc-2c963f66afa6"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoRestaurante);
        
        this.mvc.perform(post("/v1/restaurantes")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.message", is("Dono de restaurante inexistente.")));
    }

    @Test
    public void testCadastrarRestauranteCamposFaltantes() throws Exception {

        NovoRestauranteDTO novoRestaurante = new NovoRestauranteDTO(
            "",
            "",
            "",
            "",
            ""
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoRestaurante);
        
        this.mvc.perform(post("/v1/restaurantes")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(6)));
    }

    @Test
    public void testAlterarRestaurante() throws Exception {

        AlterarRestauranteDTO restaurante = new AlterarRestauranteDTO(
            "Bar do José",
            "Av. São Miguel, 500",
            "Mexicana",
            "Das 10h00 às 18h30",
            "3ec68a6b-f5ea-4985-b7b8-6ab86fe754ec"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(restaurante);
        
        this.mvc.perform(put("/v1/restaurantes/1")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.endereco", is("Av. São Miguel, 500")));
    }

    @Test
    public void testAlterarRestauranteCamposFaltantes() throws Exception {

        AlterarRestauranteDTO restaurante = new AlterarRestauranteDTO(
            "",
            "",
            "",
            "",
            ""
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(restaurante);
        
        this.mvc.perform(put("/v1/restaurantes/1")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(6)));
    }

    @Test
    public void testAlterarRestauranteUsuarioNaoDonoRestaurante() throws Exception {

        AlterarRestauranteDTO restaurante = new AlterarRestauranteDTO(
            "Bar do José",
            "Av. São Miguel, 500",
            "Mexicana",
            "Das 10h00 às 18h30",
            "7854e526-57b1-4fc0-b887-8bbf332203cb"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(restaurante);
        
        this.mvc.perform(put("/v1/restaurantes/1")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.message", is("O usuário não é um dono de restaurante.")));
    }

    @Test
    public void testDeletarRestaurante() throws Exception {
        
        this.mvc.perform(delete("/v1/restaurantes/2")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk());
    }
}
