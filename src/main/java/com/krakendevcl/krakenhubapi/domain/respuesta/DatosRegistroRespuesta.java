package com.krakendevcl.krakenhubapi.domain.respuesta;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO para el registro de una nueva respuesta.
 * Contiene el mensaje y los IDs de las entidades relacionadas.
 */
public record DatosRegistroRespuesta(
        @NotBlank String mensaje,
        @NotNull Long topicoId,
        @NotNull Long autorId) {
}
