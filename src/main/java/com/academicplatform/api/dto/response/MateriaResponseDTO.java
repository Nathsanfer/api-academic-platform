package com.academicplatform.api.dto.response;

// Importação necessária

import com.academicplatform.api.enums.StatusMateria;

public class MateriaResponseDTO {
    
    // Definição dos campos do DTO

    private Long id;
    private String nome;
    private String icone;
    private String descricao;
    private StatusMateria status;

    // Construtors

    public MateriaResponseDTO() {}

    public MateriaResponseDTO(Long id, String nome, String icone, String descricao, StatusMateria status) {
        this.id = id;
        this.nome = nome;
        this.icone = icone;
        this.descricao = descricao;
        this.status = status;
    }

    // Getters e Setters 

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getIcone() {
        return icone;
    }

    public void setIcone(String icone) {
        this.icone = icone;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public StatusMateria getStatus() {
        return status;
    }

    public void setStatus(StatusMateria status) {
        this.status = status;
    }
}
