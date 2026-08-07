package com.example.chatifpe.controller;

import com.example.chatifpe.dto.CadastroDTO;
import com.example.chatifpe.dto.LoginDTO;
import com.example.chatifpe.model.Estudante;
import com.example.chatifpe.model.Sala;
import com.example.chatifpe.repository.EstudanteRepository;
import com.example.chatifpe.repository.SalaRepository;
import com.example.chatifpe.security.TokenService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/estudantes")
public class EstudanteController {

    private final EstudanteRepository estudanteRepository;
    private final SalaRepository salaRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public EstudanteController(EstudanteRepository estudanteRepository,
                               SalaRepository salaRepository,
                               PasswordEncoder passwordEncoder,
                               TokenService tokenService) {
        this.estudanteRepository = estudanteRepository;
        this.salaRepository = salaRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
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

        String senhaCriptografada = passwordEncoder.encode(dto.getSenha());

        Estudante estudante = new Estudante(
                dto.getNome(),
                dto.getEmail(),
                dto.getMatricula(),
                senhaCriptografada,
                sala
        );

        Estudante novoEstudante = estudanteRepository.save(estudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEstudante);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
        var estudante = estudanteRepository.findByEmail(dto.email()).orElse(null);

        if (estudante == null || !passwordEncoder.matches(dto.senha(), estudante.getSenha())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("E-mail ou senha inválidos.");
        }

        String token = tokenService.gerarToken(estudante);

        return ResponseEntity.ok(Map.of(
                "token", token,
                "id", estudante.getId(),
                "nome", estudante.getNome(),
                "email", estudante.getEmail(),
                "salaId", estudante.getSala().getId()
        ));
    }
}