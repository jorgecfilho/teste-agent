package com.example.demo.controller;

import com.example.demo.entity.Vaga;
import com.example.demo.service.VagaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vagas")
public class VagaController {

    @Autowired
    private VagaService vagaService;

    @GetMapping
    public List<Vaga> getAllVagas() {
        return vagaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vaga> getVagaById(@PathVariable Long id) {
        Optional<Vaga> vaga = vagaService.findById(id);
        return vaga.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Vaga createVaga(@RequestBody Vaga vaga) {
        return vagaService.save(vaga);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vaga> updateVaga(@PathVariable Long id, @RequestBody Vaga vagaDetails) {
        Optional<Vaga> vaga = vagaService.findById(id);
        if (vaga.isPresent()) {
            Vaga updatedVaga = vaga.get();
            updatedVaga.setNome(vagaDetails.getNome());
            updatedVaga.setFaixaSalarial(vagaDetails.getFaixaSalarial());
            updatedVaga.setStatus(vagaDetails.getStatus());
            return ResponseEntity.ok(vagaService.save(updatedVaga));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVaga(@PathVariable Long id) {
        if (vagaService.findById(id).isPresent()) {
            vagaService.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}