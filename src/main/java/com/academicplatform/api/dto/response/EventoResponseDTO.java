
package com.academicplatform.api.dto.response;

// Importação necessária

import java.time.LocalDateTime;
import com.academicplatform.api.enums.TipoEvento;

public class EventoResponseDTO {

    // Definição dos campos do DTO

    private Long id;
    private String titulo;
    private String descricao;
    private TipoEvento tipo;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private Boolean diaInteiro;
    private Long turmaId;
    private String turmaNome;
    private Long criadoPorId;
    private String criadoPorNome;

    // Construtors

    public EventoResponseDTO() {
    }

    public EventoResponseDTO(
            Long id,
            String titulo,
            String descricao,
            TipoEvento tipo,
            LocalDateTime dataInicio,
            LocalDateTime dataFim,
            Boolean diaInteiro,
            Long turmaId,
            String turmaNome,
            Long criadoPorId,
            String criadoPorNome) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.tipo = tipo;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.diaInteiro = diaInteiro;
        this.turmaId = turmaId;
        this.turmaNome = turmaNome;
        this.criadoPorId = criadoPorId;
        this.criadoPorNome = criadoPorNome;
    }

    // Getters e Setters 

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public String getTurmaNome() {
        return turmaNome;
    }

    public void setTurmaNome(String turmaNome) {
        this.turmaNome = turmaNome;
    }

    public Long getCriadoPorId() {
        return criadoPorId;
    }

    public void setCriadoPorId(Long criadoPorId) {
        this.criadoPorId = criadoPorId;
    }

    public String getCriadoPorNome() {
        return criadoPorNome;
    }

    public void setCriadoPorNome(String criadoPorNome) {
        this.criadoPorNome = criadoPorNome;
    }
}
