package com.example.chatifpe.dto;

public class ChatMessageDTO {
    private String remetente;
    private String conteudo;
    private Long salaId;
    private String timestamp;

    public ChatMessageDTO() {
    }

    public ChatMessageDTO(String remetente, String conteudo, Long salaId, String timestamp) {
        this.remetente = remetente;
        this.conteudo = conteudo;
        this.salaId = salaId;
        this.timestamp = timestamp;
    }

    public String getRemetente() {
        return remetente;
    }

    public void setRemetente(String remetente) {
        this.remetente = remetente;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public Long getSalaId() {
        return salaId;
    }

    public void setSalaId(Long salaId) {
        this.salaId = salaId;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}