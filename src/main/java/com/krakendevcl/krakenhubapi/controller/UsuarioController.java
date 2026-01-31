package com.krakendevcl.krakenhubapi.controller;

import com.krakendevcl.krakenhubapi.domain.usuario.*;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

/**
 * Controlador REST para la gestión de usuarios.
 * Permite registrar, listar, actualizar y eliminar usuarios del sistema.
 */
@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping
    @Transactional
    public ResponseEntity<DatosRespuestaUsuario> registrarUsuario(
            @RequestBody @Valid DatosRegistroUsuario datosRegistroUsuario,
            UriComponentsBuilder uriComponentsBuilder) {
        var usuario = new Usuario();
        usuario.setNombre(datosRegistroUsuario.nombre());
        usuario.setCorreoElectronico(datosRegistroUsuario.correoElectronico());
        usuario.setContrasena(passwordEncoder.encode(datosRegistroUsuario.contrasena()));

        usuario = usuarioRepository.save(usuario);

        DatosRespuestaUsuario datosRespuestaUsuario = new DatosRespuestaUsuario(usuario.getId(), usuario.getNombre(),
                usuario.getCorreoElectronico());

        URI url = uriComponentsBuilder.path("/usuario/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(url).body(datosRespuestaUsuario);
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoUsuario>> listarUsuarios(@PageableDefault(size = 10) Pageable paginacion) {
        return ResponseEntity.ok(usuarioRepository.findAll(paginacion).map(DatosListadoUsuario::new));
    }

    @PutMapping
    @Transactional
    public ResponseEntity<DatosRespuestaUsuario> actualizarUsuario(
            @RequestBody @Valid DatosActualizarUsuario datosActualizarUsuario) {
        var usuario = usuarioRepository.getReferenceById(datosActualizarUsuario.id());

        if (datosActualizarUsuario.nombre() != null) {
            usuario.setNombre(datosActualizarUsuario.nombre());
        }
        if (datosActualizarUsuario.correoElectronico() != null) {
            usuario.setCorreoElectronico(datosActualizarUsuario.correoElectronico());
        }
        if (datosActualizarUsuario.contrasena() != null) {
            usuario.setContrasena(passwordEncoder.encode(datosActualizarUsuario.contrasena()));
        }

        return ResponseEntity
                .ok(new DatosRespuestaUsuario(usuario.getId(), usuario.getNombre(), usuario.getCorreoElectronico()));
    }

    /**
     * Elimina un usuario por su ID.
     *
     * @param id Identificador del usuario a eliminar.
     * @return ResponseEntity 204 No Content si se eliminó, o 404 Not Found si no
     *         existe.
     */
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity eliminarUsuario(@PathVariable Long id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Obtiene los detalles específicos de un usuario por su ID.
     *
     * @param id Identificador del usuario.
     * @return ResponseEntity con los datos del usuario.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DatosRespuestaUsuario> retornaDatosUsuario(@PathVariable Long id) {
        if (usuarioRepository.existsById(id)) {
            var usuario = usuarioRepository.getReferenceById(id);
            return ResponseEntity.ok(
                    new DatosRespuestaUsuario(usuario.getId(), usuario.getNombre(), usuario.getCorreoElectronico()));
        }
        return ResponseEntity.notFound().build();
    }
}
