package com.example.chatifpe.service;

import com.example.chatifpe.repository.MensagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MensagemCleanupService {

    @Autowired
    private MensagemRepository mensagemRepository;

    @Scheduled(fixedRate = 3600000)
    public void limparMensagensAntigas() {
        LocalDateTime limite = LocalDateTime.now().minusDays(7);

        mensagemRepository.deleteMensagensAntigas(limite);
        System.out.println("🧹 Limpeza automática: Mensagens anteriores a " + limite + " foram removidas.");
    }
}