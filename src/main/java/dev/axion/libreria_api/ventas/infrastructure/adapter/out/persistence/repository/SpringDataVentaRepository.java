package dev.axion.libreria_api.ventas.infrastructure.adapter.out.persistence.repository;

import dev.axion.libreria_api.ventas.infrastructure.adapter.out.persistence.entity.VentaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataVentaRepository extends JpaRepository<VentaEntity, Long> {
}