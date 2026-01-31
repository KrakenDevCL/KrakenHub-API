package com.krakendevcl.krakenhubapi.domain.topico;

import jakarta.validation.constraints.NotNull;

/**
 * DTO que representa los datos necesarios para actualizar un tópico existente.
 * Contiene el identificador obligatorio y campos opcionales para la edición.
 * 
 * @param id      Identificador único del tópico a modificar.
 * @param titulo  Nuevo título del tópico (opcional).
 * @param mensaje Nuevo contenido del tópico (opcional).
 */
public record DatosActualizacionTopico(
        @NotNull Long id,
        String titulo,
        String mensaje) {
}