package dev.axion.libreria_api.prestamos.application.port.in;

import dev.axion.libreria_api.prestamos.application.dto.IniciarPrestamoRequest;
import dev.axion.libreria_api.prestamos.application.dto.PrestamoResponse;

public interface IniciarPrestamoUseCase {
    PrestamoResponse iniciar(IniciarPrestamoRequest request);
}