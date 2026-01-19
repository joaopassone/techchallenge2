package br.com.fiap.techchallenge2.infrastructure.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;

import br.com.fiap.techchallenge2.application.dtos.itemCardapio.AlterarItemCardapioDTO;
import br.com.fiap.techchallenge2.application.dtos.itemCardapio.NovoItemCardapioDTO;
import jakarta.transaction.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@AutoConfigureMockMvc
@Transactional
public class ItemCardapioControllerTests {

    @Autowired
    private MockMvc mvc;

    @Test
    public void testBuscarTodosItensCardapio() throws Exception {
  
        this.mvc.perform(get("/v1/itens_cardapio")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$", hasSize(2)));
    }

    @Test
    public void testBuscarItemCardapioExistentePorId() throws Exception {
        
        this.mvc.perform(get("/v1/itens_cardapio/1")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome", is("Virado a Paulista")));
    }

    @Test
    public void testBuscarItemCardapioInexistentePorId() throws Exception {
        
        this.mvc.perform(get("/v1/itens_cardapio/5")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isNotFound());
    }

    @Test
    public void testCadastrarItemCardapio() throws Exception {

        NovoItemCardapioDTO novoItemCardapio = new NovoItemCardapioDTO(
            "Arroz",
            "Porção Arroz Branco",
            BigDecimal.valueOf(16.99),
            "S",
            "www.arroz.com/arroz.jpg"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoItemCardapio);
        
        this.mvc.perform(post("/v1/itens_cardapio")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.nome", is("Arroz")));
    }

    @Test
    public void testCadastrarItemCardapioCamposFaltantes() throws Exception {

        NovoItemCardapioDTO novoItemCardapio = new NovoItemCardapioDTO(
            "",
            "",
            BigDecimal.valueOf(16.99),
            "",
            ""
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoItemCardapio);
        
        this.mvc.perform(post("/v1/itens_cardapio")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(3)));
    }

    @Test
    public void testCadastrarItemCardapioPrecoValorNegativo() throws Exception {

        NovoItemCardapioDTO novoItemCardapio = new NovoItemCardapioDTO(
            "Arroz",
            "Porção Arroz Branco",
            BigDecimal.valueOf(-16.99),
            "S",
            "www.arroz.com/arroz.jpg"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoItemCardapio);
        
        this.mvc.perform(post("/v1/itens_cardapio")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(1)));
    }

    @Test
    public void testCadastrarItemCardapioErroCampoDisponibilidade() throws Exception {

        NovoItemCardapioDTO novoItemCardapio = new NovoItemCardapioDTO(
            "Arroz",
            "Porção Arroz Branco",
            BigDecimal.valueOf(16.99),
            "Sim",
            "www.arroz.com/arroz.jpg"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(novoItemCardapio);
        
        this.mvc.perform(post("/v1/itens_cardapio")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(1)));
    }

    @Test
    public void testAlterarItemCardapio() throws Exception {

        AlterarItemCardapioDTO itemCardapio = new AlterarItemCardapioDTO(
            "Arroz",
            "Porção Arroz Branco",
            BigDecimal.valueOf(16.99),
            "S",
            "www.arroz.com/arroz.jpg"
        );

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(itemCardapio);
        
        this.mvc.perform(put("/v1/itens_cardapio/1")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.nome", is("Arroz")))
            .andExpect(jsonPath("$.descricao", is("Porção Arroz Branco")));
    }

    @Test
    public void testAlterarItemCardapioCamposFaltantes() throws Exception {

        AlterarItemCardapioDTO itemCardapio = new AlterarItemCardapioDTO(
            "",
            "",
            BigDecimal.valueOf(16.99),
            "",
            "");

        ObjectMapper objectMapper = new ObjectMapper();
        String requisicao = objectMapper.writeValueAsString(itemCardapio);
        
        this.mvc.perform(put("/v1/itens_cardapio/1")
            .content(requisicao)
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.errors", hasSize(3)));
    }

    @Test
    public void testDeletarItemCardapio() throws Exception {
        
        this.mvc.perform(delete("/v1/itens_cardapio/2")
            .contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(status().isOk());
    }

}
