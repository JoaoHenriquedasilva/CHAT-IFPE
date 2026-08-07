package com.example.chatifpe.repository;

import com.example.chatifpe.model.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MensagemRepository extends JpaRepository<Mensagem, Long> {

    List<Mensagem> findBySalaIdOrderByDataHoraAsc(Long salaId);

    @Transactional
    @Modifying
    @Query("DELETE FROM Mensagem m WHERE m.dataHora < :limite")
    void deleteMensagensAntigas(LocalDateTime limite);
}