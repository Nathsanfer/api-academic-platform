
package com.academicplatform.api.dto.response;

// Importação necessária

import java.time.LocalTime;
import com.academicplatform.api.enums.DiaSemana;

public class HorarioAulaResponseDTO {

    // Definição dos campos do DTO

    private Long id;
    private DiaSemana diaSemana;
    private LocalTime horarioInicio;
    private LocalTime horarioFim;
    private String sala;
    private Long turmaMateriaId;
    private String turmaNome;
    private String materiaNome;
    private String professorNome;

    // Construtors 

    public HorarioAulaResponseDTO() {
    }

    public HorarioAulaResponseDTO(
            Long id,
            DiaSemana diaSemana,
            LocalTime horarioInicio,
            LocalTime horarioFim,
            String sala,
            Long turmaMateriaId,
            String turmaNome,
            String materiaNome,
            String professorNome) {

        this.id = id;
        this.diaSemana = diaSemana;
        this.horarioInicio = horarioInicio;
        this.horarioFim = horarioFim;
        this.sala = sala;
        this.turmaMateriaId = turmaMateriaId;
        this.turmaNome = turmaNome;
        this.materiaNome = materiaNome;
        this.professorNome = professorNome;
    }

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

    public Long getTurmaMateriaId() {
        return turmaMateriaId;
    }

    public void setTurmaMateriaId(Long turmaMateriaId) {
        this.turmaMateriaId = turmaMateriaId;
    }

    public String getTurmaNome() {
        return turmaNome;
    }

    public void setTurmaNome(String turmaNome) {
        this.turmaNome = turmaNome;
    }

    public String getMateriaNome() {
        return materiaNome;
    }

    public void setMateriaNome(String materiaNome) {
        this.materiaNome = materiaNome;
    }

    public String getProfessorNome() {
        return professorNome;
    }

    public void setProfessorNome(String professorNome) {
        this.professorNome = professorNome;
    }
}
