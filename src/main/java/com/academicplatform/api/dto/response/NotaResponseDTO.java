
package com.academicplatform.api.dto.response;

// Importação necessária

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class NotaResponseDTO {

    // Definição dos campos do DTO

    private Long id;
    private BigDecimal valor;
    private String feedback;
    private LocalDateTime dataLancamento;
    private Long atividadeId;
    private String atividadeTitulo;
    private Long alunoId;
    private String alunoNome;
    private String materiaNome;
    private String turmaNome;

    // Construtors

    public NotaResponseDTO() {
    }

    public NotaResponseDTO(
            Long id,
            BigDecimal valor,
            String feedback,
            LocalDateTime dataLancamento,
            Long atividadeId,
            String atividadeTitulo,
            Long alunoId,
            String alunoNome,
            String materiaNome,
            String turmaNome) {

        this.id = id;
        this.valor = valor;
        this.feedback = feedback;
        this.dataLancamento = dataLancamento;
        this.atividadeId = atividadeId;
        this.atividadeTitulo = atividadeTitulo;
        this.alunoId = alunoId;
        this.alunoNome = alunoNome;
        this.materiaNome = materiaNome;
        this.turmaNome = turmaNome;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public LocalDateTime getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(LocalDateTime dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public Long getAtividadeId() {
        return atividadeId;
    }

    public void setAtividadeId(Long atividadeId) {
        this.atividadeId = atividadeId;
    }

    public String getAtividadeTitulo() {
        return atividadeTitulo;
    }

    public void setAtividadeTitulo(String atividadeTitulo) {
        this.atividadeTitulo = atividadeTitulo;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public String getAlunoNome() {
        return alunoNome;
    }

    public void setAlunoNome(String alunoNome) {
        this.alunoNome = alunoNome;
    }

    public String getMateriaNome() {
        return materiaNome;
    }

    public void setMateriaNome(String materiaNome) {
        this.materiaNome = materiaNome;
    }

    public String getTurmaNome() {
        return turmaNome;
    }

    public void setTurmaNome(String turmaNome) {
        this.turmaNome = turmaNome;
    }
}
