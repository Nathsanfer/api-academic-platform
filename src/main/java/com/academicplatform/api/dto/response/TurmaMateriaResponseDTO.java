package com.academicplatform.api.dto.response;

public class TurmaMateriaResponseDTO {

    // Definição dos campos de DTO  

    private Long id;
    private Long turmaId;
    private String turmaNome;
    private Long materiaId;
    private String materiaNome;
    private Long professorId;
    private String professorNome;

    // Construtors

    public TurmaMateriaResponseDTO() {
    }

    public TurmaMateriaResponseDTO(
            Long id,
            Long turmaId,
            String turmaNome,
            Long materiaId,
            String materiaNome,
            Long professorId,
            String professorNome) {

        this.id = id;
        this.turmaId = turmaId;
        this.turmaNome = turmaNome;
        this.materiaId = materiaId;
        this.materiaNome = materiaNome;
        this.professorId = professorId;
        this.professorNome = professorNome;
    }

    // Getters e Setters 

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTurmaId() {
        return turmaId;
    }

    public void setTurmaId(Long turmaId) {
        this.turmaId = turmaId;
    }

    public String getTurmaNome() {
        return turmaNome;
    }

    public void setTurmaNome(String turmaNome) {
        this.turmaNome = turmaNome;
    }

    public Long getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(Long materiaId) {
        this.materiaId = materiaId;
    }

    public String getMateriaNome() {
        return materiaNome;
    }

    public void setMateriaNome(String materiaNome) {
        this.materiaNome = materiaNome;
    }

    public Long getProfessorId() {
        return professorId;
    }

    public void setProfessorId(Long professorId) {
        this.professorId = professorId;
    }

    public String getProfessorNome() {
        return professorNome;
    }

    public void setProfessorNome(String professorNome) {
        this.professorNome = professorNome;
    }
}
