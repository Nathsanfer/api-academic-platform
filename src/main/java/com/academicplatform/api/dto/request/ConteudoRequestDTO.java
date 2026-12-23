
package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import jakarta.validation.constraints.*;

public class ConteudoRequestDTO {

    // Definição das validações para os campos do DTO

    @NotBlank(message = "O título do conteúdo é obrigatório.")
    @Size(max = 120, message = "O título deve ter no máximo 120 caracteres.")
    private String titulo;

    @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres.")
    private String descricao;

    @NotNull(message = "A associação entre turma e matéria é obrigatória.")
    private Long turmaMateriaId;

    // Constructors

    public ConteudoRequestDTO() {
    }

    public ConteudoRequestDTO(String titulo, String descricao, Long turmaMateriaId) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.turmaMateriaId = turmaMateriaId;
    }

    // Getters e Setters

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Long getTurmaMateriaId() {
        return turmaMateriaId;
    }

    public void setTurmaMateriaId(Long turmaMateriaId) {
        this.turmaMateriaId = turmaMateriaId;
    }
}
