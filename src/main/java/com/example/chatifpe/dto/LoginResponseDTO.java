package com.example.chatifpe.dto;

public class LoginResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private String matricula;
    private Long salaId;
    private String salaNome;

    public LoginResponseDTO(Long id, String nome, String email, String matricula, Long salaId, String salaNome) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.matricula = matricula;
        this.salaId = salaId;
        this.salaNome = salaNome;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getMatricula() {
        return matricula;
    }

    public Long getSalaId() {
        return salaId;
    }

    public String getSalaNome() {
        return salaNome;
    }
}
