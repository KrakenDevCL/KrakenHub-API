package com.krakendevcl.krakenhubapi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.RequestParam;

import com.krakendevcl.krakenhubapi.domain.topico.DatosRegistroTopico;
import com.krakendevcl.krakenhubapi.domain.topico.Topico;
import com.krakendevcl.krakenhubapi.domain.topico.TopicoRepository;
import com.krakendevcl.krakenhubapi.domain.usuario.UsuarioRepository;
import com.krakendevcl.krakenhubapi.domain.curso.CursoRepository;
import com.krakendevcl.krakenhubapi.domain.topico.DatosActualizacionTopico;
import com.krakendevcl.krakenhubapi.domain.topico.DatosDetalleTopico;
import com.krakendevcl.krakenhubapi.infra.errores.ValidacionException;

import jakarta.validation.Valid;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PutMapping;

/**
 * Controlador para manejar las peticiones relacionadas con los tópicos del
 * foro.
 */
@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    /**
     * Registra un nuevo tópico en la plataforma.
     * Realiza validaciones de integridad referencial para el autor y el curso,
     * y garantiza que no existan duplicados (mismo título y mensaje).
     * 
     * @param datos      Datos del tópico a registrar.
     * @param uriBuilder Constructor de URIs para el encabezado 'Location'.
     * @return 201 Created con el detalle del tópico y la URI del recurso.
     */
    @PostMapping
    @Transactional
    public ResponseEntity<DatosDetalleTopico> registrar(@RequestBody @Valid DatosRegistroTopico datos,
            UriComponentsBuilder uriBuilder) {

        // Valida que el tópico no sea un duplicado exacto antes de persistir
        if (topicoRepository.existsByTituloAndMensaje(datos.titulo(), datos.mensaje())) {
            throw new ValidacionException("Ya existe un tópico registrado con los mismos datos.");
        }

        // Recupera las referencias de autor y curso; lanza EntityNotFoundException si
        // no existen
        var autor = usuarioRepository.getReferenceById(datos.idUsuario());
        var curso = cursoRepository.getReferenceById(datos.idCurso());

        // Persistencia de la nueva entidad tópica
        var topico = new Topico();
        topico.setTitulo(datos.titulo());
        topico.setMensaje(datos.mensaje());
        topico.setAutor(autor);
        topico.setCurso(curso);

        topicoRepository.save(topico);

        // Generación de URI según el estándar REST para respuestas 201
        var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));
    }

    /**
     * Obtiene una lista paginada de tópicos.
     * Permite filtrado opcional por nombre de curso y año de creación.
     * 
     * @param paginacion  Objeto con parámetros de paginación (size, page, sort).
     * @param nombreCurso Filtro por coincidencia exacta de curso.
     * @param anio        Filtro por año de creación del tópico.
     * @return Página de DatosDetalleTopico.
     */
    @GetMapping
    public ResponseEntity<Page<DatosDetalleTopico>> listar(
            @PageableDefault(size = 10, sort = { "fechaDeCreacion" }) Pageable paginacion,
            @RequestParam(required = false) String nombreCurso,
            @RequestParam(required = false) Integer anio) {

        var topicos = topicoRepository.findAllByCursoNombreAndAnio(nombreCurso, anio, paginacion)
                .map(DatosDetalleTopico::new);

        return ResponseEntity.ok(topicos);
    }

    /**
     * Recupera la información detallada de un tópico por su identificador único.
     * 
     * @param id Identificador único del tópico.
     * @return 200 OK con el detalle del recurso.
     */
    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        var topico = topicoRepository.getReferenceById(id);
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    /**
     * Actualiza los datos de un tópico existente.
     * Aplica reglas de validación para garantizar que el ID sea coherente,
     * que el registro exista en la BD y que no se generen duplicados al editar.
     * 
     * @param id    ID del recurso en la URL.
     * @param datos DTO con los cambios parciales (título, mensaje) e ID de control.
     * @return 200 OK con los datos actualizados.
     */
    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizacionTopico datos) {
        // Validación de consistencia: el ID del cuerpo debe coincidir con el recurso
        // solicitado
        if (datos.id() != null && !id.equals(datos.id())) {
            throw new ValidacionException(
                    "Inconsistencia de datos: el ID del cuerpo no coincide con el recurso solicitado.");
        }

        // Validación de existencia previa
        var optionalTopico = topicoRepository.findById(id);
        if (!optionalTopico.isPresent()) {
            throw new ValidacionException("No se encontró el tópico con el ID especificado.");
        }

        var topico = optionalTopico.get();

        // Aplicación de reglas de negocio para evitar duplicados después de la edición
        String nuevoTitulo = datos.titulo() != null ? datos.titulo() : topico.getTitulo();
        String nuevoMensaje = datos.mensaje() != null ? datos.mensaje() : topico.getMensaje();

        if (topicoRepository.existsByTituloAndMensaje(nuevoTitulo, nuevoMensaje) &&
                (!nuevoTitulo.equals(topico.getTitulo()) || !nuevoMensaje.equals(topico.getMensaje()))) {
            throw new ValidacionException("La actualización generaría un tópico que ya existe en la base de datos.");
        }

        topico.actualizarTopico(datos);

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    /**
     * Elimina físicamente un tópico de la base de datos.
     * Verifica la existencia del recurso antes de proceder.
     * 
     * @param id Identificador único del tópico a eliminar.
     * @return 204 No Content tras la eliminación exitosa.
     */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminar(@PathVariable Long id) {
        var optionalTopico = topicoRepository.findById(id);
        if (!optionalTopico.isPresent()) {
            throw new ValidacionException("No se encontró el tópico con el ID especificado.");
        }

        topicoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
