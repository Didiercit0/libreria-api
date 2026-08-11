package dev.axion.libreria_api.prestamos.application.port.in;

import dev.axion.libreria_api.prestamos.application.dto.PrestamoResponse;
import dev.axion.libreria_api.prestamos.domain.model.EstadoPrestamo;
import java.util.List;

public interface ConsultarPrestamoUseCase {
    List<PrestamoResponse> obtenerPorEstado(EstadoPrestamo estado);
    List<PrestamoResponse> obtenerPorUsuario(Long usuarioId);
}