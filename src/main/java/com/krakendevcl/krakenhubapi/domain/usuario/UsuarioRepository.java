package com.krakendevcl.krakenhubapi.domain.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

/**
 * Repositorio para la entidad Usuario.
 * Proporciona métodos heredados de JpaRepository para operaciones CRUD sobre
 * usuarios.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    UserDetails findByCorreoElectronico(String correoElectronico);
}
