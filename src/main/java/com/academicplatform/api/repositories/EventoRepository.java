package com.academicplatform.api.repositories;

// Importação dos pacotes e componentes

import org.springframework.data.jpa.repository.JpaRepository;

import com.academicplatform.api.models.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {}
