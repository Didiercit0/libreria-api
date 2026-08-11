package dev.axion.libreria_api.catalogo.infrastructure.adapter.out.persistence;

import dev.axion.libreria_api.catalogo.domain.model.Libro;
import dev.axion.libreria_api.catalogo.domain.port.out.LibroRepositoryPort;
import dev.axion.libreria_api.catalogo.infrastructure.adapter.out.persistence.entity.LibroEntity;
import dev.axion.libreria_api.catalogo.infrastructure.adapter.out.persistence.repository.SpringDataLibroRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class LibroPersistenceAdapter implements LibroRepositoryPort {

    private final SpringDataLibroRepository repository;

    public LibroPersistenceAdapter(SpringDataLibroRepository repository) {
        this.repository = repository;
    }

    @Override
    public Libro guardar(Libro libro) {
        LibroEntity entity = toEntity(libro);
        LibroEntity savedEntity = repository.save(entity);
        return toDomain(savedEntity);
    }

    @Override
    public Optional<Libro> buscarPorId(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Libro> buscarPorIsbn(String isbn) {
        return repository.findByIsbn(isbn).map(this::toDomain);
    }

    @Override
    public List<Libro> buscarPorCategoria(String categoria) {
        return repository.findByCategoriaIgnoreCase(categoria).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Libro> buscarLibrosDisponibles() {
        return repository.findByDisponibleTrue().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existePorIsbn(String isbn) {
        return repository.existsByIsbn(isbn);
    }

    private LibroEntity toEntity(Libro libro) {
        return new LibroEntity(libro.getId(), libro.getTitulo(), libro.getAutor(), libro.getIsbn(), libro.getPrecio(), libro.getCategoria(), libro.isDisponible());
    }

    private Libro toDomain(LibroEntity entity) {
        return new Libro(entity.getId(), entity.getTitulo(), entity.getAutor(), entity.getIsbn(), entity.getPrecio(), entity.getCategoria(), entity.isDisponible());
    }
}