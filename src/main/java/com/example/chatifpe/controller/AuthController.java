package com.example.chatifpe.controller;

import com.example.chatifpe.dto.CadastroDTO;
import com.example.chatifpe.dto.LoginDTO;
import com.example.chatifpe.dto.LoginResponseDTO;
import com.example.chatifpe.model.Estudante;
import com.example.chatifpe.model.Sala;
import com.example.chatifpe.repository.EstudanteRepository;
import com.example.chatifpe.repository.SalaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final EstudanteRepository estudanteRepository;
    private final SalaRepository salaRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(EstudanteRepository estudanteRepository,
                          SalaRepository salaRepository,
                          PasswordEncoder passwordEncoder) {
        this.estudanteRepository = estudanteRepository;
        this.salaRepository = salaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody CadastroDTO dto) {
        if (estudanteRepository.findByEmail(dto.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("E-mail já cadastrado!");
        }

        if (estudanteRepository.findByMatricula(dto.getMatricula()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Matrícula já cadastrada!");
        }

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

        estudanteRepository.save(estudante);
        return ResponseEntity.status(HttpStatus.CREATED).body("Estudante cadastrado com sucesso!");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
        Optional<Estudante> estudanteOptional = estudanteRepository.findByEmail(dto.getEmail());

        if (estudanteOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("E-mail ou senha inválidos!");
        }

        Estudante estudante = estudanteOptional.get();

        if (!passwordEncoder.matches(dto.getSenha(), estudante.getSenha())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("E-mail ou senha inválidos!");
        }

        LoginResponseDTO response = new LoginResponseDTO(
                estudante.getId(),
                estudante.getNome(),
                estudante.getEmail(),
                estudante.getMatricula(),
                estudante.getSala().getId(),
                estudante.getSala().getNome()
        );

        return ResponseEntity.ok(response);
    }
}