package dev.axion.libreria_api.prestamos.application.service;

import dev.axion.libreria_api.prestamos.application.dto.PrestamoResponse;
import dev.axion.libreria_api.prestamos.application.port.in.ConsultarPrestamoUseCase;
import dev.axion.libreria_api.prestamos.domain.model.EstadoPrestamo;
import dev.axion.libreria_api.prestamos.domain.model.Prestamo;
import dev.axion.libreria_api.prestamos.domain.port.out.PrestamoRepositoryPort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultarPrestamoService implements ConsultarPrestamoUseCase {

    private final PrestamoRepositoryPort repositoryPort;

    public ConsultarPrestamoService(PrestamoRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<PrestamoResponse> obtenerPorEstado(EstadoPrestamo estado) {
        return repositoryPort.buscarPorEstado(estado).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<PrestamoResponse> obtenerPorUsuario(Long usuarioId) {
        return repositoryPort.buscarPorUsuario(usuarioId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private PrestamoResponse toResponse(Prestamo prestamo) {
        return new PrestamoResponse(
                prestamo.getId(),
                prestamo.getUsuarioId(),
                prestamo.getIsbn(),
                prestamo.getTipo(),
                prestamo.getEstado(),
                prestamo.getFechaInicio(),
                prestamo.getFechaDevolucionEsperada(),
                prestamo.getFechaDevolucionReal()
        );
    }
}