package dev.axion.libreria_api.config.exception;

import java.time.LocalDateTime;

public record ErrorResponse() {
    int status,
    String error,
    String message,
    LocalDateTome timestamp
} {}