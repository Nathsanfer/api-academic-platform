
package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import java.time.LocalDateTime;
import com.academicplatform.api.enums.TipoEvento;
import jakarta.validation.constraints.*;

public class EventoRequestDTO {

    // Definição das validações para os campos do DTO

    @NotBlank(message = "O título do evento é obrigatório.")
    @Size(max = 120, message = "O título deve ter no máximo 120 caracteres.")
    private String titulo;

    @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres.")
    private String descricao;

    @NotNull(message = "O tipo do evento é obrigatório.")
    private TipoEvento tipo;

    @NotNull(message = "A data de início é obrigatória.")
    private LocalDateTime dataInicio;

    private LocalDateTime dataFim;

    @NotNull(message = "É necessário informar se o evento ocupa o dia inteiro.")
    private Boolean diaInteiro;

    private Long turmaId;

    // Construtors

    public EventoRequestDTO() {
    }

    public EventoRequestDTO(
            String titulo,
            String descricao,
            TipoEvento tipo,
            LocalDateTime dataInicio,
            LocalDateTime dataFim,
            Boolean diaInteiro,
            Long turmaId) {

        this.titulo = titulo;
        this.descricao = descricao;
        this.tipo = tipo;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.diaInteiro = diaInteiro;
        this.turmaId = turmaId;
    }

    // Getters e Setters 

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

    public TipoEvento getTipo() {
        return tipo;
    }

    public void setTipo(TipoEvento tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDateTime dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDateTime getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDateTime dataFim) {
        this.dataFim = dataFim;
    }

    public Boolean getDiaInteiro() {
        return diaInteiro;
    }

    public void setDiaInteiro(Boolean diaInteiro) {
        this.diaInteiro = diaInteiro;
    }

    public Long getTurmaId() {
        return turmaId;
    }

    public void setTurmaId(Long turmaId) {
        this.turmaId = turmaId;
    }
}
