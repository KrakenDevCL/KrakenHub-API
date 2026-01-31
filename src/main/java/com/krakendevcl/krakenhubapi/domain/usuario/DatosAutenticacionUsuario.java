package com.krakendevcl.krakenhubapi.domain.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO para capturar las credenciales de inicio de sesión de un usuario.
 * 
 * @param login Nombre de usuario o correo electrónico.
 * @param clave Contraseña del usuario.
 */
public record DatosAutenticacionUsuario(
        @NotBlank @Email String login,
        @NotBlank String clave) {
}
