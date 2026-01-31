package com.krakendevcl.krakenhubapi.infra.security;

/**
 * DTO para enviar el token JWT generado tras un login exitoso.
 */
public record DatosJWTToken(String jwToken) {
}
