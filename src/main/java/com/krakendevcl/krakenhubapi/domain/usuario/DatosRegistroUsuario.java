package com.krakendevcl.krakenhubapi.domain.usuario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

/**
 * DTO para registrar un nuevo usuario.
 * Valida que el email tenga formato correcto y la contraseña sea válida.
 */
public record DatosRegistroUsuario(
        @NotBlank String nombre,
        @NotBlank @Email String correoElectronico,
        @NotBlank @Pattern(regexp = "\\d{6}", message = "La contraseña debe tener 6 dígitos") String contrasena) {
}
