package com.example.chatifpe.dto;

public class LoginDTO {
    private String email;
    private String senha;

    public LoginDTO(){

    }

    public String getEmail(){
        return email;
    }
    public void setEmail(){
        this.email = email;
    }
    public String getSenha(){
        return senha;
    }
    public void setSenha(){
        this.senha = senha;
    }


}
