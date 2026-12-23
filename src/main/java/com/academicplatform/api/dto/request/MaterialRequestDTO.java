
package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import jakarta.validation.constraints.*;

public class MaterialRequestDTO {

    // Definição das validações para os campos do DTO

    @NotBlank(message = "O título do material é obrigatório.")
    @Size(max = 120, message = "O título deve ter no máximo 120 caracteres.")
    private String titulo;

    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres.")
    private String descricao;

    @NotBlank(message = "O tipo do material é obrigatório.")
    private String tipo;

    @NotBlank(message = "O endereço do material é obrigatório.")
    private String url;

    @NotNull(message = "O conteúdo relacionado é obrigatório.")
    private Long conteudoId;

    // Construtors

    public MaterialRequestDTO() {
    }

    public MaterialRequestDTO(
            String titulo,
            String descricao,
            String tipo,
            String url,
            Long conteudoId) {

        this.titulo = titulo;
        this.descricao = descricao;
        this.tipo = tipo;
        this.url = url;
        this.conteudoId = conteudoId;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Long getConteudoId() {
        return conteudoId;
    }

    public void setConteudoId(Long conteudoId) {
        this.conteudoId = conteudoId;
    }
}
