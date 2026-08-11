package dev.axion.libreria_api.catalogo.domain.port.out;

import dev.axion.libreria_api.catalogo.domain.model.Libro;
import java.util.List;
import java.util.Optional;

public interface LibroRepositoryPort {
    Libro guardar(Libro libro);
    Optional<Libro> buscarPorId(Long id);
    Optional<Libro> buscarPorIsbn(String isbn);
    List<Libro> buscarPorCategoria(String categoria);
    List<Libro> buscarLibrosDisponibles();
    boolean existePorIsbn(String isbn);
}