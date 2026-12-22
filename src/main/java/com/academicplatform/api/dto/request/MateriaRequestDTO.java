package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import jakarta.validation.constraints.*;

public class MateriaRequestDTO {
    
    // Definição das validações para os campos do DTO

    @NotBlank(message = "O nome da matéria é obrigatório.")
    @Size(max = 120, message = "O nome da matéria não pode ter mais de 120 caracteres.")
    private String nome;

    @NotBlank(message = "O ícone da matéria é obrigatório.")
    private String icone;

    @NotBlank(message = "A descrição da matéria é obrigatória.")
    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres.")
    private String descricao;

    // Construtors

    public MateriaRequestDTO() {}

    public MateriaRequestDTO(String nome, String icone, String descricao) {
        this.nome = nome;
        this.icone = icone;
        this.descricao = descricao;
    }

    // Getters e Setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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
    
}
