package dev.axion.libreria_api.prestamos.application.service;

import dev.axion.libreria_api.prestamos.application.dto.IniciarPrestamoRequest;
import dev.axion.libreria_api.prestamos.application.dto.PrestamoResponse;
import dev.axion.libreria_api.prestamos.application.port.in.FinalizarPrestamoUseCase;
import dev.axion.libreria_api.prestamos.application.port.in.IniciarPrestamoUseCase;
import dev.axion.libreria_api.prestamos.domain.model.Prestamo;
import dev.axion.libreria_api.prestamos.domain.port.out.CatalogoPrestamoIntegrationPort;
import dev.axion.libreria_api.prestamos.domain.port.out.PrestamoRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class GestionPrestamoService implements IniciarPrestamoUseCase, FinalizarPrestamoUseCase {

    private final PrestamoRepositoryPort prestamoRepository;
    private final CatalogoPrestamoIntegrationPort catalogoIntegration;

    public GestionPrestamoService(PrestamoRepositoryPort prestamoRepository, CatalogoPrestamoIntegrationPort catalogoIntegration) {
        this.prestamoRepository = prestamoRepository;
        this.catalogoIntegration = catalogoIntegration;
    }

    @Override
    public PrestamoResponse iniciar(IniciarPrestamoRequest request) {
        if (!catalogoIntegration.existeLibroActivo(request.isbn())) {
            throw new IllegalArgumentException("El libro con ISBN " + request.isbn() + " no existe o está dado de baja.");
        }

        if (prestamoRepository.existePrestamoEnCursoParaIsbn(request.isbn())) {
            throw new IllegalStateException("El ejemplar ya se encuentra prestado actualmente.");
        }

        Prestamo nuevoPrestamo = new Prestamo(
                null,
                request.usuarioId(),
                request.isbn(),
                request.tipo()
        );

        Prestamo prestamoGuardado = prestamoRepository.guardar(nuevoPrestamo);
        return toResponse(prestamoGuardado);
    }

    @Override
    public PrestamoResponse finalizar(Long idPrestamo) {
        Prestamo prestamo = prestamoRepository.buscarPorId(idPrestamo)
                .orElseThrow(() -> new IllegalArgumentException("Préstamo no encontrado con ID: " + idPrestamo));
        prestamo.registrarDevolucion();

        Prestamo prestamoActualizado = prestamoRepository.guardar(prestamo);
        return toResponse(prestamoActualizado);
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