package com.example.chatifpe.controller;

import com.example.chatifpe.dto.ChatMessageDTO;
import com.example.chatifpe.model.Estudante;
import com.example.chatifpe.model.Mensagem;
import com.example.chatifpe.model.Sala;
import com.example.chatifpe.repository.EstudanteRepository;
import com.example.chatifpe.repository.MensagemRepository;
import com.example.chatifpe.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class ChatController {

    @Autowired
    private MensagemRepository mensagemRepository;

    @Autowired
    private EstudanteRepository estudanteRepository;

    @Autowired
    private SalaRepository salaRepository;

    @GetMapping("/api/salas/{salaId}/mensagens")
    public List<ChatMessageDTO> buscarHistoricoMensagens(@PathVariable Long salaId) {
        List<Mensagem> mensagens = mensagemRepository.findBySalaIdOrderByDataHoraAsc(salaId);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");

        return mensagens.stream().map(m -> new ChatMessageDTO(
                m.getEstudante().getNome(),
                m.getConteudo(),
                m.getSala().getId(),
                m.getDataHora().format(formatter)
        )).collect(Collectors.toList());
    }

    @MessageMapping("/chat.enviarMensagem/{salaId}")
    @SendTo("/topic/sala/{salaId}")
    public ChatMessageDTO enviarMensagem(@DestinationVariable Long salaId, ChatMessageDTO dto) {
        Estudante estudante = estudanteRepository.findByNome(dto.getRemetente())
                .orElseThrow(() -> new RuntimeException("Estudante não encontrado"));

        Sala sala = salaRepository.findById(salaId)
                .orElseThrow(() -> new RuntimeException("Sala não encontrada"));

        Mensagem mensagem = new Mensagem(dto.getConteudo(), estudante, sala);
        Mensagem mensagemSalva = mensagemRepository.save(mensagem);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
        dto.setTimestamp(mensagemSalva.getDataHora().format(formatter));
        dto.setSalaId(salaId);

        return dto;
    }
}