package com.escuelaconductores.api.util;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Utilidad para construir respuestas estandarizadas de la API
 */
public class ApiResponseUtils {

    private ApiResponseUtils() {
        // Constructor privado para clase utilitaria
    }

    /**
     * Crea una respuesta de éxito
     */
    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(
            true,
            message,
            data,
            null,
            LocalDateTime.now()
        );
    }

    /**
     * Crea una respuesta de éxito sin mensaje
     */
    public static <T> ApiResponse<T> success(T data) {
        return success(data, "Operación exitosa");
    }

    /**
     * Crea una respuesta de error
     */
    public static <T> ApiResponse<T> error(String message, Map<String, String> errors) {
        return new ApiResponse<>(
            false,
            message,
            null,
            errors,
            LocalDateTime.now()
        );
    }

    /**
     * Crea una respuesta de error simple
     */
    public static <T> ApiResponse<T> error(String message) {
        return error(message, null);
    }

    /**
     * Crea una respuesta de error de validación
     */
    public static <T> ApiResponse<T> validationError(Map<String, String> errors) {
        return error("Error de validación", errors);
    }

    /**
     * Clase interna para la estructura de respuesta
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ApiResponse<T> {
        private boolean success;
        private String message;
        private T data;
        private Map<String, String> errors;
        private LocalDateTime timestamp;
    }
}
