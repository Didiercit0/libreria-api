package dev.axion.libreria_api.prestamos.domain.port.out;

import dev.axion.libreria_api.prestamos.domain.model.Prestamo;
import java.util.Optional;

public interface PrestamoRepositoryPort {
    Prestamo guardar(Prestamo prestamo);
    Optional<Prestamo> buscarPorId(Long id);
    boolean existePrestamoEnCursoParaIsbn(String isbn);
    java.util.List<Prestamo> buscarPorEstado(dev.axion.libreria_api.prestamos.domain.model.EstadoPrestamo estado);
    java.util.List<Prestamo> buscarPorUsuario(Long usuarioId);
}