package com.example.chatifpe.controller;

import com.example.chatifpe.dto.ChatMessageDTO;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
public class ChatController {


    @MessageMapping("/chat.enviarMensagem/{salaId}")
    @SendTo("/topic/sala/{salaId}")
    public ChatMessageDTO enviarMensagem(@DestinationVariable Long salaId, ChatMessageDTO mensagem) {
        String horaAtual = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
        mensagem.setTimestamp(horaAtual);
        mensagem.setSalaId(salaId);

        return mensagem;
    }
}