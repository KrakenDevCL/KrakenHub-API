package com.krakendevcl.krakenhubapi.domain.respuesta;

import java.time.LocalDateTime;

import com.krakendevcl.krakenhubapi.domain.topico.Topico;
import com.krakendevcl.krakenhubapi.domain.usuario.Usuario;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Representa una respuesta dada a un tópico específico.
 */
@Table(name = "respuestas")
@Entity(name = "Respuesta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Respuesta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Contenido del mensaje de respuesta. */
    @Column(columnDefinition = "TEXT")
    private String mensaje;

    /** Tópico al cual pertenece esta respuesta. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topico_id")
    private Topico topico;

    /** Fecha y hora de publicación. Se asigna automáticamente. */
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    /** Autor de la respuesta. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    /** Indica si esta respuesta marca el tópico como solucionado. */
    private Boolean solucion = false;
}
