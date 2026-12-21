package com.academicplatform.api.models;

// Importação das bibliotecas e componentes

import jakarta.persistence.*;
import java.time.LocalTime;

import com.academicplatform.api.enums.DiaSemana;

@Entity
@Table(name = "horarios-aulas")
public class HorarioAula {
    
    // Atributos da classe

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DiaSemana diaSemana;

    @Column(nullable = false)
    private LocalTime horarioInicio;

    @Column(nullable = false)
    private LocalTime horarioFim;

    @Column(nullable = false)
    private String sala;

    @ManyToOne
    @JoinColumn(name = "turma-materia-id", nullable = false)
    private TurmaMateria turmaMateria;

    // Construtors

    public HorarioAula() {}

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DiaSemana getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(DiaSemana diaSemana) {
        this.diaSemana = diaSemana;
    }

    public LocalTime getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(LocalTime horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public LocalTime getHorarioFim() {
        return horarioFim;
    }

    public void setHorarioFim(LocalTime horarioFim) {
        this.horarioFim = horarioFim;
    }

    public String getSala() {
        return sala;
    }

    public void setSala(String sala) {
        this.sala = sala;
    }

    public TurmaMateria getTurmaMateria() {
        return turmaMateria;
    }

    public void setTurmaMateria(TurmaMateria turmaMateria) {
        this.turmaMateria = turmaMateria;
    }
    
}
