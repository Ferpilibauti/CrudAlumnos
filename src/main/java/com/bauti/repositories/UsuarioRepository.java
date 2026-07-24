package com.bauti.repositories;
import org.springframework.data.jpa.repository.JpaRepository;

import com.bauti.entities.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByUsername(String username); 
}