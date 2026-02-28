package com.escuelaconductores.api.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class DatabaseException extends RuntimeException {
    private String operation;

    public DatabaseException(String message) {
        super(message);
    }

    public DatabaseException(String message, String operation) {
        super(message);
        this.operation = operation;
    }

    public String getOperation() {
        return operation;
    }
}
