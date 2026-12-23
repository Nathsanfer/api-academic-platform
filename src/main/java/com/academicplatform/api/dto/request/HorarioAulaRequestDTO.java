
package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import java.time.LocalTime;
import com.academicplatform.api.enums.DiaSemana;
import jakarta.validation.constraints.*;

public class HorarioAulaRequestDTO {

    // Definição das validações para os campos do DTO

    @NotNull(message = "O dia da semana é obrigatório.")
    private DiaSemana diaSemana;

    @NotNull(message = "O horário de início é obrigatório.")
    private LocalTime horarioInicio;

    @NotNull(message = "O horário de término é obrigatório.")
    private LocalTime horarioFim;

    @Size(max = 50, message = "A sala deve ter no máximo 50 caracteres.")
    private String sala;

    @NotNull(message = "A associação entre turma e matéria é obrigatória.")
    private Long turmaMateriaId;

    // Construtors

    public HorarioAulaRequestDTO() {
    }

    public HorarioAulaRequestDTO(
            DiaSemana diaSemana,
            LocalTime horarioInicio,
            LocalTime horarioFim,
            String sala,
            Long turmaMateriaId) {

        this.diaSemana = diaSemana;
        this.horarioInicio = horarioInicio;
        this.horarioFim = horarioFim;
        this.sala = sala;
        this.turmaMateriaId = turmaMateriaId;
    }

    // Getters e Setters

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
}
