package com.krakendevcl.krakenhubapi.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repositorio de persistencia para la entidad {@link Topico}.
 * Encapsula la lógica de acceso a datos y consultas personalizadas para el
 * foro.
 */
public interface TopicoRepository extends JpaRepository<Topico, Long> {

    /**
     * Verifica la existencia de un tópico con una combinación específica de título
     * y mensaje.
     * Se utiliza principalmente para validaciones de integridad de negocio (evitar
     * duplicados).
     * 
     * @param titulo  Título exacto a buscar.
     * @param mensaje Contenido exacto a buscar.
     * @return {@code true} si ya existe un tópico con esa combinación única,
     *         {@code false} en caso contrario.
     */
    boolean existsByTituloAndMensaje(String titulo, String mensaje);

    /**
     * Realiza una búsqueda avanzada de tópicos aplicando filtros dinámicos.
     * Si los parámetros son {@code null}, la consulta omite el filtro
     * correspondiente.
     * 
     * @param nombreCurso Nombre del curso asociado (opcional).
     * @param anio        Año de creación extraído de la marca temporal (opcional).
     * @param paginacion  Configuración de paginación y ordenamiento.
     * @return Una página de entidades {@link Topico} que cumplen con los criterios.
     */
    @Query("SELECT t FROM Topico t WHERE (:nombreCurso IS NULL OR t.curso.nombre = :nombreCurso) AND (:anio IS NULL OR YEAR(t.fechaDeCreacion) = :anio)")
    Page<Topico> findAllByCursoNombreAndAnio(String nombreCurso, Integer anio, Pageable paginacion);
}
