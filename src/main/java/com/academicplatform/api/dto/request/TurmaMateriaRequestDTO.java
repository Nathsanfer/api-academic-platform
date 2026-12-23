package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import jakarta.validation.constraints.*;

public class TurmaMateriaRequestDTO {

    // Definição das validações para os campos do DTO

    @NotNull(message = "A turma é obrigatória.")
    private Long turmaId;

    @NotNull(message = "A matéria é obrigatória.")
    private Long materiaId;

    @NotNull(message = "O professor é obrigatório.")
    private Long professorId;

    // Construtors

    public TurmaMateriaRequestDTO() {
    }

    public TurmaMateriaRequestDTO(
            Long turmaId,
            Long materiaId,
            Long professorId) {

        this.turmaId = turmaId;
        this.materiaId = materiaId;
        this.professorId = professorId;
    }

    // Getters e Setters

    public Long getTurmaId() {
        return turmaId;
    }

    public void setTurmaId(Long turmaId) {
        this.turmaId = turmaId;
    }

    public Long getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(Long materiaId) {
        this.materiaId = materiaId;
    }

    public Long getProfessorId() {
        return professorId;
    }

    public void setProfessorId(Long professorId) {
        this.professorId = professorId;
    }
}
