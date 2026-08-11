package dev.axion.libreria_api.prestamos.infrastructure.adapter.out.persistence;

import dev.axion.libreria_api.prestamos.domain.model.EstadoPrestamo;
import dev.axion.libreria_api.prestamos.domain.model.Prestamo;
import dev.axion.libreria_api.prestamos.domain.port.out.PrestamoRepositoryPort;
import dev.axion.libreria_api.prestamos.infrastructure.adapter.out.persistence.entity.PrestamoEntity;
import dev.axion.libreria_api.prestamos.infrastructure.adapter.out.persistence.repository.SpringDataPrestamoRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class PrestamoPersistenceAdapter implements PrestamoRepositoryPort {

    private final SpringDataPrestamoRepository repository;

    public PrestamoPersistenceAdapter(SpringDataPrestamoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Prestamo guardar(Prestamo prestamo) {
        PrestamoEntity entity = new PrestamoEntity();
        entity.setId(prestamo.getId());
        entity.setUsuarioId(prestamo.getUsuarioId());
        entity.setIsbn(prestamo.getIsbn());
        entity.setTipo(prestamo.getTipo());
        entity.setEstado(prestamo.getEstado());
        entity.setFechaInicio(prestamo.getFechaInicio());
        entity.setFechaDevolucionEsperada(prestamo.getFechaDevolucionEsperada());
        entity.setFechaDevolucionReal(prestamo.getFechaDevolucionReal());

        PrestamoEntity saved = repository.save(entity);

        return toDomain(saved);
    }

    @Override
    public Optional<Prestamo> buscarPorId(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public boolean existePrestamoEnCursoParaIsbn(String isbn) {
        return repository.existsByIsbnAndEstado(isbn, EstadoPrestamo.EN_CURSO);
    }

    private Prestamo toDomain(PrestamoEntity entity) {
        return new Prestamo(
                entity.getId(),
                entity.getUsuarioId(),
                entity.getIsbn(),
                entity.getTipo(),
                entity.getEstado(),
                entity.getFechaInicio(),
                entity.getFechaDevolucionEsperada(),
                entity.getFechaDevolucionReal()
        );
    }

    @Override
    public java.util.List<Prestamo> buscarPorEstado(EstadoPrestamo estado) {
        return repository.findByEstado(estado).stream()
                .map(this::toDomain)
                .collect(java.util.stream.Collectors.toList());
    }

    @Override
    public java.util.List<Prestamo> buscarPorUsuario(Long usuarioId) {
        return repository.findByUsuarioId(usuarioId).stream()
                .map(this::toDomain)
                .collect(java.util.stream.Collectors.toList());
    }
}