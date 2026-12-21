package com.academicplatform.api.dto.response;

public class TurmaResponseDTO {
    
    // Definição dos campos do DTO

    private Long id;
    private String codigo;
    private String nome;
    private int semestre;
    private String status;

    // Construtors

    public TurmaResponseDTO() {}

    public TurmaResponseDTO(Long id, String codigo, String nome, int semestre, String status) {
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.semestre = semestre;
        this.status = status;
    }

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    

}
