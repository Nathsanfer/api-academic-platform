
package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.validation.constraints.*;

public class AtividadeRequestDTO {

    // Definição das validações para os campos do DTO

    @NotBlank(message = "O título da atividade é obrigatório.")
    @Size(max = 120, message = "O título deve ter no máximo 120 caracteres.")
    private String titulo;

    @NotBlank(message = "A descrição da atividade é obrigatória.")
    @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres.")
    private String descricao;

    private LocalDateTime dataEntrega;

    @NotNull(message = "O valor máximo da atividade é obrigatório.")
    @DecimalMin(value = "0.01", message = "O valor máximo deve ser maior que zero.")
    private BigDecimal valorMaximo;

    @NotNull(message = "A associação entre turma e matéria é obrigatória.")
    private Long turmaMateriaId;

    // Construtors

    public AtividadeRequestDTO() {
    }

    public AtividadeRequestDTO(
            String titulo,
            String descricao,
            LocalDateTime dataEntrega,
            BigDecimal valorMaximo,
            Long turmaMateriaId) {

        this.titulo = titulo;
        this.descricao = descricao;
        this.dataEntrega = dataEntrega;
        this.valorMaximo = valorMaximo;
        this.turmaMateriaId = turmaMateriaId;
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

    public LocalDateTime getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDateTime dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public BigDecimal getValorMaximo() {
        return valorMaximo;
    }

    public void setValorMaximo(BigDecimal valorMaximo) {
        this.valorMaximo = valorMaximo;
    }

    public Long getTurmaMateriaId() {
        return turmaMateriaId;
    }

    public void setTurmaMateriaId(Long turmaMateriaId) {
        this.turmaMateriaId = turmaMateriaId;
    }
}
