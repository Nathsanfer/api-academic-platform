
package com.academicplatform.api.dto.response;

// IMportação necessária

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AtividadeResponseDTO {

    // Definição dos campos do DTO

    private Long id;
    private String titulo;
    private String descricao;
    private LocalDateTime dataEntrega;
    private BigDecimal valorMaximo;
    private Long turmaMateriaId;
    private String materiaNome;
    private String turmaNome;

    // Construtors

    public AtividadeResponseDTO() {
    }

    public AtividadeResponseDTO(
            Long id,
            String titulo,
            String descricao,
            LocalDateTime dataEntrega,
            BigDecimal valorMaximo,
            Long turmaMateriaId,
            String materiaNome,
            String turmaNome) {

        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataEntrega = dataEntrega;
        this.valorMaximo = valorMaximo;
        this.turmaMateriaId = turmaMateriaId;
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
