package com.example.chatifpe.controller;

import com.example.chatifpe.model.Estudante;
import com.example.chatifpe.repository.EstudanteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

    private final EstudanteRepository estudanteRepository;

    public EstudanteController (EstudanteRepository estudanteRepository) {
        this.estudanteRepository = estudanteRepository;
    }

    @GetMapping
    public List<Estudante> listarTodos(){
        return estudanteRepository.findAll();
    }
    @PostMapping
    public ResponseEntity<Estudante> cadastrar(@RequestBody Estudante estudante) {
        Estudante novoEstudante = estudanteRepository.save(estudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEstudante);
    }
}
