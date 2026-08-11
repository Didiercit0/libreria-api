package dev.axion.libreria_api.catalogo.application.service;

import dev.axion.libreria_api.catalogo.application.dto.LibroResponse;
import dev.axion.libreria_api.catalogo.application.port.in.ConsultarCatalogoUseCase;
import dev.axion.libreria_api.catalogo.domain.model.Libro;
import dev.axion.libreria_api.catalogo.domain.port.out.LibroRepositoryPort;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ConsultarCatalogoService implements ConsultarCatalogoUseCase {

    private final LibroRepositoryPort repositoryPort;

    public ConsultarCatalogoService(LibroRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<LibroResponse> obtenerDisponibles() {
        return repositoryPort.buscarLibrosDisponibles().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LibroResponse> obtenerPorCategoria(String categoria) {
        return repositoryPort.buscarPorCategoria(categoria).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public LibroResponse obtenerPorIsbn(String isbn) {
        Libro libro = repositoryPort.buscarPorIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Libro con ISBN " + isbn + " no encontrado."));
        return toResponse(libro);
    }

    private LibroResponse toResponse(Libro libro) {
        return new LibroResponse(libro.getId(), libro.getTitulo(), libro.getAutor(), libro.getIsbn(), libro.getPrecio(), libro.getCategoria(), libro.isDisponible());
    }
}