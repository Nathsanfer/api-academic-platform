
package com.academicplatform.api.dto.response;

public class MaterialResponseDTO {

    // Definição dos campos do DTO

    private Long id;
    private String titulo;
    private String descricao;
    private String tipo;
    private String url;
    private Long conteudoId;
    private String conteudoTitulo;

    // Construtors

    public MaterialResponseDTO() {
    }

    public MaterialResponseDTO(
            Long id,
            String titulo,
            String descricao,
            String tipo,
            String url,
            Long conteudoId,
            String conteudoTitulo) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.tipo = tipo;
        this.url = url;
        this.conteudoId = conteudoId;
        this.conteudoTitulo = conteudoTitulo;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getConteudoTitulo() {
        return conteudoTitulo;
    }

    public void setConteudoTitulo(String conteudoTitulo) {
        this.conteudoTitulo = conteudoTitulo;
    }
}
