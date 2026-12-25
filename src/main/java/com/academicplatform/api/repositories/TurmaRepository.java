package com.academicplatform.api.repositories;

// Importação dos pacotes e componentes

import org.springframework.data.jpa.repository.JpaRepository;

import com.academicplatform.api.models.Turma;

public interface TurmaRepository extends JpaRepository<Turma, Long> {

    boolean existsByCodigo(String codigo);
}
