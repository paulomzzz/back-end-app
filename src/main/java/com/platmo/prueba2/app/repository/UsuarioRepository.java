package com.platmo.prueba2.app.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.platmo.prueba2.app.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByNombre(String nombre);
}