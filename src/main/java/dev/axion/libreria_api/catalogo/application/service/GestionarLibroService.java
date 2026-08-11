package dev.axion.libreria_api.catalogo.application.service;

import dev.axion.libreria_api.catalogo.application.port.in.GestionarLibroUseCase;
import dev.axion.libreria_api.catalogo.domain.model.Libro;
import dev.axion.libreria_api.catalogo.domain.port.out.LibroRepositoryPort;
import org.springframework.stereotype.Service;

@Service
public class GestionarLibroService implements GestionarLibroUseCase {

    private final LibroRepositoryPort repositoryPort;

    public GestionarLibroService(LibroRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public void darDeBaja(Long id) {
        Libro libro = repositoryPort.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("No se encontró el libro con ID: " + id));
        libro.setDisponible(false);
        repositoryPort.guardar(libro);
    }
}