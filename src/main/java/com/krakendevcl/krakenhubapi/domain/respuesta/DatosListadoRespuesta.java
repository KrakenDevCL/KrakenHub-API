package com.krakendevcl.krakenhubapi.domain.respuesta;

public record DatosListadoRespuesta(Long id, String mensaje, String autor, String topico, Boolean solucion) {

    public DatosListadoRespuesta(Respuesta respuesta) {
        this(respuesta.getId(), respuesta.getMensaje(), respuesta.getAutor().getNombre(),
                respuesta.getTopico().getTitulo(), respuesta.getSolucion());
    }
}
