package com.academicplatform.api.models;

// Importação das bliotecas e componentes

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "turmas-materias")
public class TurmaMateria {
    
    // Atributos da classe

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "turma-id", nullable = false)
    private Turma turma;

    @ManyToOne
    @JoinColumn(name = "materia-id", nullable = false)
    private Materia materia;

    @ManyToOne
    @JoinColumn(name = "professor-id", nullable = false)
    private Usuario professor;

    @OneToMany(mappedBy = "turmaMateria")
    private List<Conteudo> conteudos;

    // Construtors

    public TurmaMateria() {}

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public Materia getMateria() {
        return materia;
    }

    public void setMateria(Materia materia) {
        this.materia = materia;
    }

    public Usuario getProfessor() {
        return professor;
    }

    public void setProfessor(Usuario professor) {
        this.professor = professor;
    }
    
}
