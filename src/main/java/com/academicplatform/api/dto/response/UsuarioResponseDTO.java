package com.academicplatform.api.dto.response;

// Importação necessária

import com.academicplatform.api.enums.Perfil;

public class UsuarioResponseDTO {
    
    // Definição dos campos do DTO

    private Long id;
    private String nome;
    private String telefone;
    private String email;
    private Perfil perfil;

    // Construtors

    public UsuarioResponseDTO() {}

    public UsuarioResponseDTO(Long id, String nome, String telefone, String email, Perfil perfil) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.perfil = perfil;
    }

    // Getters e Setters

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

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }
}
