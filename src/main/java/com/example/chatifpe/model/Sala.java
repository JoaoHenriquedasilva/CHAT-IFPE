package com.example.chatifpe.model;

import jakarta.persistence.*;

@Entity
@Table(name = "td_sala")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nome;

    @Column(length = 255)
    private String descricao;

    @Column(columnDefinition = "TEXT")
    private String informacoesFixas;

    public Sala() {}

    public Sala(String nome, String descricao) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getInformacoesFixas() {
        return informacoesFixas;
    }

    public void setInformacoesFixas(String informacoesFixas) {
        this.informacoesFixas = informacoesFixas;
    }
}