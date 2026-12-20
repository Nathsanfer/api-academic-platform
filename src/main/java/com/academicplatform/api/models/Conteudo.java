package com.academicplatform.api.models;

// Importação das bibliotecas e componentes

import jakarta.persistence.*;

@Entity
@Table(name = "conteudos")
public class Conteudo {

    // Atributos da classe

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String titulo;

    @Column(nullable = false, length = 500)
    private String descricao;

    @Column(nullable = false)
    private int ordem;

    @ManyToOne
    @JoinColumn(name = "turma-materia-id", nullable = false)
    private TurmaMateria turmaMateria;

    // Construtors

    public Conteudo() {}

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

    public int getOrdem() {
        return ordem;
    }

    public void setOrdem(int ordem) {
        this.ordem = ordem;
    }

    public TurmaMateria getTurmaMateria() {
        return turmaMateria;
    }

    public void setTurmaMateria(TurmaMateria turmaMateria) {
        this.turmaMateria = turmaMateria;
    }
    
}
