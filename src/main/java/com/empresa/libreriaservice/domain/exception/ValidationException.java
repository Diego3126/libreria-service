package com.empresa.libreriaservice.domain.exception;

import org.springframework.validation.BindingResult;

/**
 * Excepción personalizada para manejar errores de validación
 * de los datos enviados en las solicitudes.
 */
public class ValidationException extends RuntimeException {

    private static final String DEFAULT_MESSAGE = "Error de validación de datos.";

    private final BindingResult result;

    public ValidationException(BindingResult result) {
        super(DEFAULT_MESSAGE);
        this.result = result;
    }

    public BindingResult getResult() {
        return result;
    }
}
