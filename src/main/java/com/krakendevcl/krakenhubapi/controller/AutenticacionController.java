package com.krakendevcl.krakenhubapi.controller;

import com.krakendevcl.krakenhubapi.domain.usuario.DatosAutenticacionUsuario;
import com.krakendevcl.krakenhubapi.domain.usuario.Usuario;
import com.krakendevcl.krakenhubapi.infra.security.DatosJWTToken;
import com.krakendevcl.krakenhubapi.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador para manejar las peticiones de autenticación.
 */
@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    /**
     * Endpoint para autenticar a un usuario y retornar un token JWT.
     * 
     * @param datosAutenticacion Datos de login y clave.
     * @return 200 OK con el token JWT generado en el cuerpo.
     */
    @PostMapping
    public ResponseEntity<DatosJWTToken> autenticarUsuario(
            @RequestBody @Valid DatosAutenticacionUsuario datosAutenticacion) {
        Authentication authToken = new UsernamePasswordAuthenticationToken(datosAutenticacion.login(),
                datosAutenticacion.clave());
        var usuarioAutenticado = authenticationManager.authenticate(authToken);

        var jwToken = tokenService.generarToken((Usuario) usuarioAutenticado.getPrincipal());

        return ResponseEntity.ok(new DatosJWTToken(jwToken));
    }
}
