package com.example.chatifpe.controller;

import com.example.chatifpe.dto.CadastroDTO;
import com.example.chatifpe.model.Estudante;
import com.example.chatifpe.model.Sala;
import com.example.chatifpe.repository.EstudanteRepository;
import com.example.chatifpe.repository.SalaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

    private final EstudanteRepository estudanteRepository;
    private final SalaRepository salaRepository;

    public EstudanteController(EstudanteRepository estudanteRepository, SalaRepository salaRepository) {
        this.estudanteRepository = estudanteRepository;
        this.salaRepository = salaRepository;
    }

    @GetMapping
    public List<Estudante> listarTodos() {
        return estudanteRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody CadastroDTO dto) {
        Sala sala = salaRepository.findById(dto.getSalaId()).orElse(null);
        if (sala == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Sala não encontrada!");
        }

        Estudante estudante = new Estudante(
                dto.getNome(),
                dto.getEmail(),
                dto.getMatricula(),
                dto.getSenha(),
                sala
        );

        Estudante novoEstudante = estudanteRepository.save(estudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEstudante);
    }
}