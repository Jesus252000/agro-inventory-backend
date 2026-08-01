package com.agro.inventory.repository;

import com.agro.inventory.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Consulta automática para buscar un usuario por su correo electrónico
    Optional<Usuario> findByEmail(String email);
}
