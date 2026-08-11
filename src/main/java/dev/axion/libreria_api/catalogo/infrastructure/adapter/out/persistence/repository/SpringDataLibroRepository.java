package dev.axion.libreria_api.catalogo.infrastructure.adapter.out.persistence.repository;

import dev.axion.libreria_api.catalogo.infrastructure.adapter.out.persistence.entity.LibroEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SpringDataLibroRepository extends JpaRepository<LibroEntity, Long> {
    boolean existsByIsbn(String isbn);
    Optional<LibroEntity> findByIsbn(String isbn);
    List<LibroEntity> findByCategoriaIgnoreCase(String categoria);
    List<LibroEntity> findByDisponibleTrue();
}