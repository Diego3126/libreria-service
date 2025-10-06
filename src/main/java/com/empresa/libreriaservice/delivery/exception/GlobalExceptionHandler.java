package com.empresa.libreriaservice.delivery.exception;

import com.empresa.libreriaservice.domain.exception.*;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String ERROR = "error";
    private static final String MENSAJE = "mensaje";
    private static final String LIBRERIA = "libreria";
    private static final String LIBRERIAS = "librerias";
    private static final String STATUS = "status";

    // 📘 Página sin librerías
    @ExceptionHandler(PaginaSinLibreriasException.class)
    public ResponseEntity<Map<String, Object>> handlePaginaSinLibrerias(PaginaSinLibreriasException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MENSAJE, ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    // 📘 Sin librerías en general
    @ExceptionHandler(SinLibreriasException.class)
    public ResponseEntity<Map<String, Object>> handleSinLibrerias(SinLibreriasException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MENSAJE, ex.getMessage());
        response.put(LIBRERIAS, null);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // 📘 No hay librerías en la base de datos
    @ExceptionHandler(NoHayLibreriasException.class)
    public ResponseEntity<Map<String, Object>> handleNoHayLibrerias(NoHayLibreriasException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MENSAJE, "No hay librerías en la base de datos.");
        response.put(LIBRERIAS, null);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // 📘 Librería no encontrada
    @ExceptionHandler(LibreriaNoEncontradaException.class)
    public ResponseEntity<Map<String, Object>> handleLibreriaNoEncontrada(LibreriaNoEncontradaException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(ERROR, ex.getMessage());
        response.put(STATUS, HttpStatus.NOT_FOUND.value());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    // 📘 Librería existente
    @ExceptionHandler(LibreriaExistenteException.class)
    public ResponseEntity<Map<String, Object>> handleLibreriaExistente(LibreriaExistenteException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(ERROR, ex.getMessage());
        response.put(STATUS, HttpStatus.BAD_REQUEST.value());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    // 📘 Error de validación
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(ValidationException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MENSAJE, ex.getMessage());

        List<String> errors = ex.getResult().getFieldErrors()
                .stream()
                .map(err -> "El campo '" + err.getField() + "' " + err.getDefaultMessage())
                .toList();

        response.put(ERROR, errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // 📘 Error en base de datos
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String, Object>> handleDataAccessException(DataAccessException ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(MENSAJE, "Error al consultar la base de datos.");
        response.put(ERROR, ex.getMessage().concat(": ").concat(
                ex.getMostSpecificCause() != null ? ex.getMostSpecificCause().getMessage() : ""));
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    // 📘 Error general no controlado
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneralException(Exception ex) {
        Map<String, Object> response = new HashMap<>();
        response.put(ERROR, "Error inesperado: " + ex.getMessage());
        response.put(STATUS, HttpStatus.INTERNAL_SERVER_ERROR.value());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
