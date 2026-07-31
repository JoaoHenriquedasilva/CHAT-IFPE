package com.example.chatifpe.controller;

import com.example.chatifpe.model.Sala;
import com.example.chatifpe.repository.SalaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salas")
public class SalaController {

    private final SalaRepository salaRepository;

    public SalaController(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    @GetMapping
    public List<Sala> listarTodas() {
        return salaRepository.findAll();
    }
}