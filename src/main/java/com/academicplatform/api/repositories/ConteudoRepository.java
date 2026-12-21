package com.academicplatform.api.repositories;

// Importação dos pacotes e componentes

import org.springframework.data.jpa.repository.JpaRepository;

import com.academicplatform.api.models.Conteudo;

public interface ConteudoRepository extends JpaRepository<Conteudo, Long> {}
