package com.example.chatifpe.repository;

import com.example.chatifpe.model.Estudante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstudanteRepository extends JpaRepository<Estudante,Long> {

    Optional<Estudante> findByMatricula(String matricula);
    Optional<Estudante> findByEmail(String email);
    Optional<Estudante> findByNome(String nome);
}
