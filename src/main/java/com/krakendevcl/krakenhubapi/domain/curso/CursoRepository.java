package com.krakendevcl.krakenhubapi.domain.curso;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para la entidad Curso.
 * Proporciona métodos heredados de JpaRepository para operaciones CRUD sobre
 * cursos.
 */
public interface CursoRepository extends JpaRepository<Curso, Long> {

}
