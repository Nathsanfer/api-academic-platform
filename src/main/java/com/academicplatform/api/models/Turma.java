package com.academicplatform.api.models;

// Importação das bibliotecas e componentes

import jakarta.persistence.*;
import java.util.List;

import com.academicplatform.api.enums.StatusTurma;

@Entity
@Table(name = "turmas")
public class Turma {
    
    // Atributos da classe

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String codigo;

    @Column(nullable = false, length = 120)
    private String nome;

    @Column(nullable = false)
    private int semestre = 1;

    @Column(nullable = false)
    private int ano;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusTurma status = StatusTurma.ATIVA;

    @OneToMany(mappedBy = "turma")
    private List<Usuario> usuarios;

    // Construtors

    public Turma() {}

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public StatusTurma getStatus() {
        return status;
    }

    public void setStatus(StatusTurma status) {
        this.status = status;
    }

    public List<Usuario> getUsuarios() {
    return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }
}
