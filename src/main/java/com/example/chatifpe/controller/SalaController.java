package com.example.chatifpe.controller;

import com.example.chatifpe.model.Sala;
import com.example.chatifpe.repository.SalaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/salas")
public class SalaController {

    private final SalaRepository salaRepository;

    public SalaController(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    @GetMapping
    public List<Sala> listarTodas() {
        return salaRepository.findAllByOrderByIdAsc();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sala> buscarPorId(@PathVariable Long id) {
        return salaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Transactional
    @PutMapping("/{id}/informacoes")
    public ResponseEntity<Sala> atualizarInformacoesFixas(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return salaRepository.findById(id).map(sala -> {
            String novasInformacoes = body.get("informacoesFixas");
            sala.setInformacoesFixas(novasInformacoes);
            Sala salaAtualizada = salaRepository.save(sala);
            return ResponseEntity.ok(salaAtualizada);
        }).orElse(ResponseEntity.notFound().build());
    }
}