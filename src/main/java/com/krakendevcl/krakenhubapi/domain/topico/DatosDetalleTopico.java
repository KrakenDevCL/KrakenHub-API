package com.krakendevcl.krakenhubapi.domain.topico;

import java.time.LocalDateTime;

/**
 * DTO detallado utilizado para exponer la información completa de un tópico.
 * Incluye datos transformados de las asociaciones (nombre de autor y curso).
 * 
 * @param id            Identificador único.
 * @param titulo        Título del tópico.
 * @param mensaje       Contenido detallado.
 * @param fechaCreacion Fecha y hora de alta en el sistema.
 * @param status        Estado actual del flujo de discusión.
 * @param autor         Nombre legible del usuario creador.
 * @param curso         Nombre del curso relacionado.
 */
public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        Status status,
        String autor,
        String curso) {

    /**
     * Constructor compacto para realizar el mapeo directo desde la entidad de
     * dominio.
     * 
     * @param topico Entidad persistente de la cual se extraen los datos.
     */
    public DatosDetalleTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaDeCreacion(),
                topico.getStatus(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre());
    }
}
