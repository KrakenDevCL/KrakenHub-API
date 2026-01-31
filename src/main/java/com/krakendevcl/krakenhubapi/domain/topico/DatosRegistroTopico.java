package com.krakendevcl.krakenhubapi.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO utilizado para capturar la información requerida en la creación de un
 * nuevo tópico.
 * Incluye validaciones básicas de presencia de datos.
 * 
 * @param titulo    Título inicial del hilo de discusión.
 * @param mensaje   Contenido o pregunta detallada.
 * @param idUsuario Identificador del autor (debe existir en el sistema).
 * @param idCurso   Identificador del curso asociado (debe existir en el
 *                  sistema).
 */
public record DatosRegistroTopico(
        @NotBlank String titulo,
        @NotBlank String mensaje,
        @NotNull Long idUsuario,
        @NotNull Long idCurso) {
}
