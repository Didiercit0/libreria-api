package dev.axion.libreria_api.prestamos.application.dto;

import dev.axion.libreria_api.prestamos.domain.model.TipoPrestamo;

public record IniciarPrestamoRequest(
        Long usuarioId,
        String isbn,
        TipoPrestamo tipo
) {}