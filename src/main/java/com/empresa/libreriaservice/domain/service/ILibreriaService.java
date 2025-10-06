package com.empresa.libreriaservice.domain.service;

import com.empresa.libreriaservice.domain.model.Libreria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * Interface que define los métodos que se pueden realizar sobre la entidad Libreria
 */
public interface ILibreriaService {
    Libreria save(Libreria libreria);
    void delete(Libreria libreria);
    Optional<Libreria> findById(Long id);
    Libreria update(Libreria libreria);
    List<Libreria> findAll();
    Page<Libreria> findAll(Pageable pageable);
}
