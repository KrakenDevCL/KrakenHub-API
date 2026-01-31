package com.krakendevcl.krakenhubapi.domain.respuesta;

import java.time.LocalDateTime;

public record DatosRetornoRespuesta(
        String mensaje,
        LocalDateTime fechaCreacion,
        String autor,
        String topico,
        Boolean solucion) {

    public DatosRetornoRespuesta(Respuesta respuesta) {
        this(respuesta.getMensaje(),
                respuesta.getFechaCreacion(),
                respuesta.getAutor().getNombre(),
                respuesta.getTopico().getTitulo(),
                respuesta.getSolucion());
    }
}
