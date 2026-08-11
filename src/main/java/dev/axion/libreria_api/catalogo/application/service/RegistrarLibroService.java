package dev.axion.libreria_api.catalogo.application.service;

import dev.axion.libreria_api.catalogo.application.dto.LibroRequest;
import dev.axion.libreria_api.catalogo.application.dto.LibroResponse;
import dev.axion.libreria_api.catalogo.application.port.in.RegistrarLibroUseCase;
import dev.axion.libreria_api.catalogo.domain.model.Libro;
import dev.axion.libreria_api.catalogo.domain.port.out.LibroRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class RegistrarLibroService implements RegistrarLibroUseCase {

    private final LibroRepositoryPort libroRepositoryPort;

    public RegistrarLibroService(LibroRepositoryPort libroRepositoryPort) {
        this.libroRepositoryPort = libroRepositoryPort;
    }

    @Override
    public LibroResponse registrar(LibroRequest request) {
        if (libroRepositoryPort.existePorIsbn(request.isbn())) {
            throw new IllegalArgumentException("Ya existe un libro con este ISBN: " + request.isbn());
        }

        Libro nuevoLibro = new Libro(
                null,
                request.titulo(),
                request.autor(),
                request.isbn(),
                request.precio(),
                request.categoria(),
                true
        );

        Libro libroGuardado = libroRepositoryPort.guardar(nuevoLibro);

        return new LibroResponse(
                libroGuardado.getId(),
                libroGuardado.getTitulo(),
                libroGuardado.getAutor(),
                libroGuardado.getIsbn(),
                libroGuardado.getPrecio(),
                libroGuardado.getCategoria(),
                libroGuardado.isDisponible()
        );
    }
}