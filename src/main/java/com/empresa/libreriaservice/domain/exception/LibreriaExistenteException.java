package com.empresa.libreriaservice.domain.exception;

/**
 * Excepción personalizada lanzada cuando se intenta registrar
 * una librería que ya existe en la base de datos.
 */
public class LibreriaExistenteException extends RuntimeException {

    public LibreriaExistenteException(String nombre) {
        super("La librería con nombre '" + nombre + "' ya existe.");
    }
}
