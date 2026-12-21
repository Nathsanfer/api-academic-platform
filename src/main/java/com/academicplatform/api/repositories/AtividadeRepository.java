package com.academicplatform.api.repositories;

// Importação dos pacotes e componentes

import org.springframework.data.jpa.repository.JpaRepository;

import com.academicplatform.api.models.Atividade;

public interface AtividadeRepository extends JpaRepository<Atividade, Long> {}
