package dev.axion.libreria_api.prestamos.application.dto;

import dev.axion.libreria_api.prestamos.domain.model.EstadoPrestamo;
import dev.axion.libreria_api.prestamos.domain.model.TipoPrestamo;
import java.time.LocalDateTime;

public record PrestamoResponse(
        Long id,
        Long usuarioId,
        String isbn,
        TipoPrestamo tipo,
        EstadoPrestamo estado,
        LocalDateTime fechaInicio,
        LocalDateTime fechaDevolucionEsperada,
        LocalDateTime fechaDevolucionReal
) {}