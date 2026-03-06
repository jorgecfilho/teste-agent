package com.example.demo.controller;

import com.example.demo.entity.Colaborador;
import com.example.demo.repository.ColaboradorRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ColaboradorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private ColaboradorRepository colaboradorRepository;

    @BeforeEach
    void setUp() {
        colaboradorRepository.deleteAll();
    }

    @Test
    void testCreateColaborador() throws Exception {
        Colaborador colaborador = new Colaborador("John", "Doe", "john.doe@example.com", "123456789", "123.456.789-00");

        mockMvc.perform(post("/api/colaboradores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(colaborador)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.nome", is("John")))
                .andExpect(jsonPath("$.sobrenome", is("Doe")))
                .andExpect(jsonPath("$.email", is("john.doe@example.com")))
                .andExpect(jsonPath("$.telefone", is("123456789")))
                .andExpect(jsonPath("$.cpf", is("123.456.789-00")));
    }

    @Test
    void testGetColaboradorById() throws Exception {
        Colaborador colaborador = new Colaborador("Jane", "Doe", "jane.doe@example.com", "987654321", "987.654.321-00");
        colaborador = colaboradorRepository.save(colaborador);

        mockMvc.perform(get("/api/colaboradores/" + colaborador.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(colaborador.getId().intValue())))
                .andExpect(jsonPath("$.nome", is("Jane")))
                .andExpect(jsonPath("$.sobrenome", is("Doe")))
                .andExpect(jsonPath("$.email", is("jane.doe@example.com")))
                .andExpect(jsonPath("$.telefone", is("987654321")))
                .andExpect(jsonPath("$.cpf", is("987.654.321-00")));
    }

    @Test
    void testUpdateColaborador() throws Exception {
        Colaborador colaborador = new Colaborador("Alice", "Smith", "alice.smith@example.com", "111222333", "111.222.333-44");
        colaborador = colaboradorRepository.save(colaborador);

        colaborador.setNome("Alice Updated");
        colaborador.setSobrenome("Smith Updated");

        mockMvc.perform(put("/api/colaboradores/" + colaborador.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(colaborador)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(colaborador.getId().intValue())))
                .andExpect(jsonPath("$.nome", is("Alice Updated")))
                .andExpect(jsonPath("$.sobrenome", is("Smith Updated")))
                .andExpect(jsonPath("$.email", is("alice.smith@example.com")))
                .andExpect(jsonPath("$.telefone", is("111222333")))
                .andExpect(jsonPath("$.cpf", is("111.222.333-44")));
    }

    @Test
    void testDeleteColaborador() throws Exception {
        Colaborador colaborador = new Colaborador("Bob", "Brown", "bob.brown@example.com", "444555666", "444.555.666-77");
        colaborador = colaboradorRepository.save(colaborador);

        mockMvc.perform(delete("/api/colaboradores/" + colaborador.getId()))
                .andExpect(status().isNoContent());

        Optional<Colaborador> deletedColaborador = colaboradorRepository.findById(colaborador.getId());
        assert(deletedColaborador.isEmpty());
    }

    @Test
    void testGetAllColaboradores() throws Exception {
        Colaborador colaborador1 = new Colaborador("Charlie", "White", "charlie.white@example.com", "777888999", "777.888.999-00");
        Colaborador colaborador2 = new Colaborador("Diana", "Green", "diana.green@example.com", "000111222", "000.111.222-33");

        colaboradorRepository.save(colaborador1);
        colaboradorRepository.save(colaborador2);

        mockMvc.perform(get("/api/colaboradores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].nome", is("Charlie")))
                .andExpect(jsonPath("$[1].nome", is("Diana")));
    }
}