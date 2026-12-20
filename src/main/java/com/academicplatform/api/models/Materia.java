package com.academicplatform.api.models;

// Importação das bibliotecas e componentes

import jakarta.persistence.*;

import com.academicplatform.api.enums.StatusMateria;

@Entity
@Table(name = "materias")
public class Materia {
    
    // Atributos da classe

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false)
    private String icone;

    @Column(nullable = false, length = 255)
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMateria status = StatusMateria.ATIVA;

    // Construtors

    public Materia() {}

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

    public StatusMateria getStatus() {
        return status;
    }

    public void setStatus(StatusMateria status) {
        this.status = status;
    }

    
}
