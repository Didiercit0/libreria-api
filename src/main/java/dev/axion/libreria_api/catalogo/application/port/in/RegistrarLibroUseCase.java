package dev.axion.libreria_api.catalogo.application.port.in;

import dev.axion.libreria_api.catalogo.application.dto.LibroRequest;
import dev.axion.libreria_api.catalogo.application.dto.LibroResponse;

public interface RegistrarLibroUseCase {
    LibroResponse registrar(LibroRequest request);
}