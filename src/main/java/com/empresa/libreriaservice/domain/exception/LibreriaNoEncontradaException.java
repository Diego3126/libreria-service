package com.empresa.libreriaservice.domain.exception;

/**
 * Excepción personalizada lanzada cuando no se encuentra
 * una entidad Libreria con el ID especificado.
 */
public class LibreriaNoEncontradaException extends RuntimeException {

    public LibreriaNoEncontradaException(Long id) {
        super("La librería con ID " + id + " no fue encontrada.");
    }
}
