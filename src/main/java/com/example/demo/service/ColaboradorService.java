package com.example.demo.service;

import com.example.demo.entity.Colaborador;
import com.example.demo.repository.ColaboradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ColaboradorService {

    private final ColaboradorRepository colaboradorRepository;

    @Autowired
    public ColaboradorService(ColaboradorRepository colaboradorRepository) {
        this.colaboradorRepository = colaboradorRepository;
    }

    public List<Colaborador> findAll() {
        return colaboradorRepository.findAll();
    }

    public Optional<Colaborador> findById(Long id) {
        return colaboradorRepository.findById(id);
    }

    public Colaborador save(Colaborador colaborador) {
        return colaboradorRepository.save(colaborador);
    }

    public Colaborador update(Long id, Colaborador updatedColaborador) {
        return colaboradorRepository.findById(id).map(existingColaborador -> {
            existingColaborador.setNome(updatedColaborador.getNome());
            existingColaborador.setSobrenome(updatedColaborador.getSobrenome());
            existingColaborador.setEmail(updatedColaborador.getEmail());
            existingColaborador.setTelefone(updatedColaborador.getTelefone());
            existingColaborador.setCpf(updatedColaborador.getCpf());
            return colaboradorRepository.save(existingColaborador);
        }).orElseThrow(() -> new RuntimeException("Colaborador not found with id " + id));
    }

    public void deleteById(Long id) {
        if (colaboradorRepository.existsById(id)) {
            colaboradorRepository.deleteById(id);
        } else {
            throw new RuntimeException("Colaborador not found with id " + id);
        }
    }
}