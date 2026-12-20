package com.academicplatform.api.models;

// Importação das bibliotecas e componentes

import jakarta.persistence.*;

import com.academicplatform.api.enums.TipoMaterial;

@Entity
@Table(name = "materiais")
public class Material {
    
    // Atributos da classe

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoMaterial tipo;

    @Column(nullable = false)
    private String url;

    @ManyToOne
    @JoinColumn(name = "conteudo-id", nullable = false)
    private Conteudo conteudo;

    // Construtors

    public Material() {}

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

    public TipoMaterial getTipo() {
        return tipo;
    }

    public void setTipo(TipoMaterial tipo) {
        this.tipo = tipo;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Conteudo getConteudo() {
        return conteudo;
    }

    public void setConteudo(Conteudo conteudo) {
        this.conteudo = conteudo;
    }
    
}
