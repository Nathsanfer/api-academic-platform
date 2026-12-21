package com.academicplatform.api.repositories;

// Importação dos pacotes e componentes

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.academicplatform.api.models.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);

}
