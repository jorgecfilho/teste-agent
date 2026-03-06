package com.example.demo.controller;

import com.example.demo.entity.Vaga;
import com.example.demo.service.VagaService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VagaControllerTest {

    @Mock
    private VagaService vagaService;

    @InjectMocks
    private VagaController vagaController;

    public VagaControllerTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetVagaById() {
        Vaga vaga = new Vaga();
        vaga.setId(1L);
        when(vagaService.findById(1L)).thenReturn(Optional.of(vaga));

        ResponseEntity<Vaga> response = vagaController.getVagaById(1L);
        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1L, response.getBody().getId());
    }

    @Test
    void testCreateVaga() {
        Vaga vaga = new Vaga();
        vaga.setNome("Developer");
        when(vagaService.save(vaga)).thenReturn(vaga);

        Vaga result = vagaController.createVaga(vaga);
        assertEquals("Developer", result.getNome());
    }
}