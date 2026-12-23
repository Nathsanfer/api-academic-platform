
package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes 

import java.math.BigDecimal;
import jakarta.validation.constraints.*;

public class NotaRequestDTO {

    // Definição das validações para os campos do DTO

    @NotNull(message = "A atividade é obrigatória.")
    private Long atividadeId;

    @NotNull(message = "O aluno é obrigatório.")
    private Long alunoId;

    @NotNull(message = "O valor da nota é obrigatório.")
    @DecimalMin(value = "0.00", message = "A nota não pode ser negativa.")
    private BigDecimal valor;

    @Size(max = 1000, message = "O feedback deve ter no máximo 1000 caracteres.")
    private String feedback;

    // Construtors

    public NotaRequestDTO() {
    }

    public NotaRequestDTO(
            Long atividadeId,
            Long alunoId,
            BigDecimal valor,
            String feedback) {

        this.atividadeId = atividadeId;
        this.alunoId = alunoId;
        this.valor = valor;
        this.feedback = feedback;
    }

    // Getters e Setters

    public Long getAtividadeId() {
        return atividadeId;
    }

    public void setAtividadeId(Long atividadeId) {
        this.atividadeId = atividadeId;
    }

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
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
}
