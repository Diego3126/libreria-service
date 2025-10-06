package com.empresa.libreriaservice.domain.repository;

import com.empresa.libreriaservice.domain.model.Libreria;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interface que hereda de JpaRepository para realizar las
 * operaciones de CRUD, paginación y ordenamiento sobre la entidad Libreria
 */
public interface ILibreriaRepository extends JpaRepository<Libreria, Long> {
}
