package com.example.demo.service;

import com.example.demo.entity.Vaga;
import com.example.demo.repository.VagaRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class VagaServiceTest {

    @Mock
    private VagaRepository vagaRepository;

    @InjectMocks
    private VagaService vagaService;

    public VagaServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindById() {
        Vaga vaga = new Vaga();
        vaga.setId(1L);
        when(vagaRepository.findById(1L)).thenReturn(Optional.of(vaga));

        Optional<Vaga> result = vagaService.findById(1L);
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    void testSave() {
        Vaga vaga = new Vaga();
        vaga.setNome("Developer");
        when(vagaRepository.save(vaga)).thenReturn(vaga);

        Vaga result = vagaService.save(vaga);
        assertEquals("Developer", result.getNome());
    }
}