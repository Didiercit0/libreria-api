package dev.axion.libreria_api.prestamos.domain.port.out;

public interface CatalogoPrestamoIntegrationPort {
    boolean existeLibroActivo(String isbn);
}