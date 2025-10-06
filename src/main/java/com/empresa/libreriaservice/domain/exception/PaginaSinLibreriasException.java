package com.empresa.libreriaservice.domain.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class PaginaSinLibreriasException extends RuntimeException {
    private final int page;

    public PaginaSinLibreriasException(int page) {
        super("La página " + page + " no contiene librerías.");
        this.page = page;
    }

    public int getPage() {
        return page;
    }
}
