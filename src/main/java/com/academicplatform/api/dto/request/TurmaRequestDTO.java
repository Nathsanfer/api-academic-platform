package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import jakarta.validation.constraints.*;

public class TurmaRequestDTO {

    // Definição das validações para os campos do DTO
    
    @NotBlank(message = "O código da turma é obrigatório.")
    @Size(max = 20, message = "O código da turma não pode ter mais de 20 caracteres.")
    private String codigo;

    @NotBlank(message = "O nome da turma é obrigatório.")
    @Size(max = 120, message = "O nome da turma não pode ter mais de 120 caracteres.")
    private String nome;

    @NotNull(message = "O semestre da turma é obrigatório.")
    @Min(value = 1, message = "O semestre deve ser um valor positivo.")
    private int semestre;

    @Size(max = 255, message = "A descrição da turma não pode ter mais de 255 caracteres.")
    private String descricao;

    // Construtors

    public TurmaRequestDTO() {}

    public TurmaRequestDTO(String codigo, String nome, int semestre, String descricao) {
        this.codigo = codigo;
        this.nome = nome;
        this.semestre = semestre;
        this.descricao = descricao;
    }

    // Getters e Setters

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
