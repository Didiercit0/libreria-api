package dev.axion.libreria_api.prestamos.infrastructure.adapter.out.persistence.repository;

import dev.axion.libreria_api.prestamos.domain.model.EstadoPrestamo;
import dev.axion.libreria_api.prestamos.infrastructure.adapter.out.persistence.entity.PrestamoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataPrestamoRepository extends JpaRepository<PrestamoEntity, Long> {
    boolean existsByIsbnAndEstado(String isbn, EstadoPrestamo estado);
    java.util.List<PrestamoEntity> findByEstado(dev.axion.libreria_api.prestamos.domain.model.EstadoPrestamo estado);
    java.util.List<PrestamoEntity> findByUsuarioId(Long usuarioId);
}