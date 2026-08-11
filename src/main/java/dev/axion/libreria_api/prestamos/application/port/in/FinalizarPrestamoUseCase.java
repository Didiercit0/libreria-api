package dev.axion.libreria_api.prestamos.application.port.in;

import dev.axion.libreria_api.prestamos.application.dto.PrestamoResponse;

public interface FinalizarPrestamoUseCase {
    PrestamoResponse finalizar(Long idPrestamo);
}