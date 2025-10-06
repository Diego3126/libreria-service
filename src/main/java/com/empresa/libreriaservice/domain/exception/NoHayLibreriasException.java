package com.empresa.libreriaservice.domain.exception;

public class NoHayLibreriasException extends RuntimeException {
    public NoHayLibreriasException() {
        super("No hay librerías en la base de datos.");
    }
}
