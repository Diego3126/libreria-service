package com.empresa.libreriaservice.domain.service;

import com.empresa.libreriaservice.domain.model.Libreria;
import com.empresa.libreriaservice.domain.repository.ILibreriaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Clase que implementa los métodos de la interfaz ILibreriaService
 * para realizar las operaciones de negocio sobre la entidad Libreria
 */
@Service
public class LibreriaServiceImpl implements ILibreriaService {

    private final ILibreriaRepository libreriaRepository;

    public LibreriaServiceImpl(ILibreriaRepository libreriaRepository) {
        this.libreriaRepository = libreriaRepository;
    }

    @Override
    @Transactional
    public Libreria save(Libreria libreria) {
        return libreriaRepository.save(libreria);
    }

    @Override
    @Transactional
    public void delete(Libreria libreria) {
        libreriaRepository.delete(libreria);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Libreria> findById(Long id) {
        return libreriaRepository.findById(id);
    }

    @Override
    @Transactional
    public Libreria update(Libreria libreria) {
        return libreriaRepository.save(libreria);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Libreria> findAll() {
        return libreriaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Libreria> findAll(Pageable pageable) {
        return libreriaRepository.findAll(pageable);
    }
}
