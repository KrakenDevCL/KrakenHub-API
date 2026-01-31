package com.krakendevcl.krakenhubapi.domain.topico;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.krakendevcl.krakenhubapi.domain.curso.Curso;
import com.krakendevcl.krakenhubapi.domain.respuesta.Respuesta;
import com.krakendevcl.krakenhubapi.domain.usuario.Usuario;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad de dominio que representa un tópico o tema de discusión en el foro.
 * Gestiona el ciclo de vida de un hilo de discusión, sus meta-datos y sus
 * respuestas asociadas.
 */
@Table(name = "topicos")
@Entity(name = "Topico")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Título descriptivo que resume el tema de discusión. */
    private String titulo;

    /** Contenido detallado del tópico, soportando textos extensos. */
    @Column(columnDefinition = "TEXT")
    private String mensaje;

    /**
     * Marca temporal de creación del recurso. Se inicializa en el constructor por
     * defecto.
     */
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaDeCreacion = LocalDateTime.now();

    /** Representación del estado interno del tópico dentro del flujo del foro. */
    @Enumerated(EnumType.STRING)
    private Status status = Status.NUEVO;

    /**
     * Relación con el usuario autor del tópico. Utiliza Fetch Lazy para
     * optimización.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    /**
     * Relación con el curso al que pertenece la discusión. Utiliza Fetch Lazy para
     * optimización.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id")
    private Curso curso;

    /** Colección de respuestas asociadas al tópico, gestionadas en cascada. */
    @OneToMany(mappedBy = "topico", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Respuesta> respuestas = new ArrayList<>();

    /**
     * Aplica actualizaciones parciales a la entidad basadas en los datos
     * proporcionados en el DTO.
     * Solo modifica los campos que no sean nulos en el objeto de entrada.
     * 
     * @param datos Objeto con los nuevos valores para título y mensaje.
     */
    public void actualizarTopico(@Valid DatosActualizacionTopico datos) {
        if (datos.titulo() != null) {
            this.titulo = datos.titulo();
        }
        if (datos.mensaje() != null) {
            this.mensaje = datos.mensaje();
        }
    }

    /**
     * Realiza un cierre lógico del tópico cambiando su estado a CERRADO.
     * Este método se utiliza para marcar el fin de la discusión sin eliminar
     * físicamente el registro (si se opta por borrado lógico).
     */
    public void eliminar() {
        this.status = Status.CERRADO;
    }
}
