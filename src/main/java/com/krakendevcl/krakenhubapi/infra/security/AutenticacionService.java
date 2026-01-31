package com.krakendevcl.krakenhubapi.infra.security;

import com.krakendevcl.krakenhubapi.domain.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Servicio encargado de la lógica de autenticación de usuarios.
 * Implementa UserDetailsService para que Spring Security pueda cargar los datos
 * del usuario durante el login.
 */
@Service
public class AutenticacionService implements UserDetailsService {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return repository.findByCorreoElectronico(username);
    }
}
