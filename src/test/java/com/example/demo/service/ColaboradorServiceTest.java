package com.example.demo.service;

import com.example.demo.entity.Colaborador;
import com.example.demo.repository.ColaboradorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ColaboradorServiceTest {

    @InjectMocks
    private ColaboradorService colaboradorService;

    @Mock
    private ColaboradorRepository colaboradorRepository;

    private Colaborador colaborador;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        colaborador = new Colaborador();
        colaborador.setId(1L);
        colaborador.setNome("John");
        colaborador.setSobrenome("Doe");
        colaborador.setEmail("john.doe@example.com");
        colaborador.setTelefone("1234567890");
        colaborador.setCpf("12345678901");
    }

    @Test
    void testSaveColaborador() {
        when(colaboradorRepository.save(any(Colaborador.class))).thenReturn(colaborador);

        Colaborador savedColaborador = colaboradorService.saveColaborador(colaborador);

        assertNotNull(savedColaborador);
        assertEquals("John", savedColaborador.getNome());
        verify(colaboradorRepository, times(1)).save(colaborador);
    }

    @Test
    void testFindColaboradorById() {
        when(colaboradorRepository.findById(1L)).thenReturn(Optional.of(colaborador));

        Colaborador foundColaborador = colaboradorService.findColaboradorById(1L);

        assertNotNull(foundColaborador);
        assertEquals(1L, foundColaborador.getId());
        verify(colaboradorRepository, times(1)).findById(1L);
    }

    @Test
    void testFindColaboradorById_NotFound() {
        when(colaboradorRepository.findById(1L)).thenReturn(Optional.empty());

        Colaborador foundColaborador = colaboradorService.findColaboradorById(1L);

        assertNull(foundColaborador);
        verify(colaboradorRepository, times(1)).findById(1L);
    }

    @Test
    void testDeleteColaborador() {
        doNothing().when(colaboradorRepository).deleteById(1L);

        colaboradorService.deleteColaborador(1L);

        verify(colaboradorRepository, times(1)).deleteById(1L);
    }
}