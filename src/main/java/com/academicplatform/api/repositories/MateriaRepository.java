package com.academicplatform.api.repositories;

// Importação dos pacotes e componentes

import org.springframework.data.jpa.repository.JpaRepository;

import com.academicplatform.api.models.Materia;

public interface MateriaRepository extends JpaRepository<Materia, Long> {}
