package com.empresa.libreriaservice.domain.exception;

public class SinLibreriasException extends RuntimeException {
    public SinLibreriasException(int page) {
        super("No hay librerías en la página solicitada: " + page);
    }
}
