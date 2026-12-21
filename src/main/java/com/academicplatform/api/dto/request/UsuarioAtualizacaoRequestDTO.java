package com.academicplatform.api.dto.request;

// Importação das bibliotecas e componentes

import jakarta.validation.constraints.*;

public class UsuarioAtualizacaoRequestDTO {
    
    // Definição das validações para os campos do DTO

    @NotBlank(message = "O nome é obrigatório.")
    @Size(max = 100, message = "O nome não pode ter mais de 100 caracteres.")
    private String nome;

    @NotBlank(message = "O email é obrigatório.")
    @Email(message = "Informe um email válido.")
    @Size(max = 100, message = "O email não pode ter mais de 100 caracteres.")
    private String email;

    // Construtors

    public UsuarioAtualizacaoRequestDTO() {}

    // Getters e Setters

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
