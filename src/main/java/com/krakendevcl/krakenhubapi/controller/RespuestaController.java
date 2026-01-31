package com.krakendevcl.krakenhubapi.controller;

import com.krakendevcl.krakenhubapi.domain.respuesta.*;
import com.krakendevcl.krakenhubapi.domain.topico.TopicoRepository;
import com.krakendevcl.krakenhubapi.domain.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

/**
 * Controlador REST para la gestión de respuestas a tópicos.
 * Permite crear, listar, actualizar y eliminar respuestas.
 */
@RestController
@RequestMapping("/respuestas")
public class RespuestaController {

    @Autowired
    private RespuestaRepository respuestaRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Registra una nueva respuesta para un tópico específico.
     * vincula la respuesta con el tópico y el autor proporcionados.
     *
     * @param datosRegistro        DTO con el mensaje y los IDs de tópico y autor.
     * @param uriComponentsBuilder Builder para la URI de respuesta.
     * @return ResponseEntity con la respuesta creada.
     */
    @PostMapping
    @Transactional
    public ResponseEntity<DatosRetornoRespuesta> registrarRespuesta(
            @RequestBody @Valid DatosRegistroRespuesta datosRegistro,
            UriComponentsBuilder uriComponentsBuilder) {
        var topico = topicoRepository.findById(datosRegistro.topicoId())
                .orElseThrow(() -> new RuntimeException("Topico no encontrado"));
        var autor = usuarioRepository.findById(datosRegistro.autorId())
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));

        var respuesta = new Respuesta();
        respuesta.setMensaje(datosRegistro.mensaje());
        respuesta.setTopico(topico);
        respuesta.setAutor(autor);

        respuesta = respuestaRepository.save(respuesta);

        var datosRetorno = new DatosRetornoRespuesta(respuesta);

        URI url = uriComponentsBuilder.path("/respuestas/{id}").buildAndExpand(respuesta.getId()).toUri();
        return ResponseEntity.created(url).body(datosRetorno);
    }

    /**
     * Lista todas las respuestas registradas en el sistema.
     *
     * @param paginacion Configuración de paginación.
     * @return Página de respuestas.
     */
    @GetMapping
    public ResponseEntity<Page<DatosListadoRespuesta>> listarRespuestas(
            @PageableDefault(size = 10) Pageable paginacion) {
        return ResponseEntity.ok(respuestaRepository.findAll(paginacion).map(DatosListadoRespuesta::new));
    }

    /**
     * Actualiza el contenido o el estado de solución de una respuesta.
     *
     * @param datosActualizar DTO con los datos a modificar.
     * @return ResponseEntity con la respuesta actualizada.
     */
    @PutMapping
    @Transactional
    public ResponseEntity<DatosRetornoRespuesta> actualizarRespuesta(
            @RequestBody @Valid DatosActualizarRespuesta datosActualizar) {
        var respuesta = respuestaRepository.getReferenceById(datosActualizar.id());

        if (datosActualizar.mensaje() != null) {
            respuesta.setMensaje(datosActualizar.mensaje());
        }
        if (datosActualizar.solucion() != null) {
            respuesta.setSolucion(datosActualizar.solucion());
        }

        return ResponseEntity.ok(new DatosRetornoRespuesta(respuesta));
    }

    /**
     * Elimina una respuesta por su ID.
     *
     * @param id Identificador de la respuesta a eliminar.
     * @return ResponseEntity 204 No Content.
     */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminarRespuesta(@PathVariable Long id) {
        if (respuestaRepository.existsById(id)) {
            respuestaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Obtiene los detalles de una respuesta por su ID.
     *
     * @param id Identificador de la respuesta.
     * @return ResponseEntity con los datos de la respuesta.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DatosRetornoRespuesta> retornaDatosRespuesta(@PathVariable Long id) {
        if (respuestaRepository.existsById(id)) {
            var respuesta = respuestaRepository.getReferenceById(id);
            return ResponseEntity.ok(new DatosRetornoRespuesta(respuesta));
        }
        return ResponseEntity.notFound().build();
    }
}
