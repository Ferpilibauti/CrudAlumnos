package com.bauti.Repositorios;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bauti.Entidades.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username); 
}