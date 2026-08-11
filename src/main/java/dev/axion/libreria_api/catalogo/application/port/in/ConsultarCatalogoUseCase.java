package dev.axion.libreria_api.catalogo.application.port.in;

import dev.axion.libreria_api.catalogo.application.dto.LibroResponse;
import java.util.List;

public interface ConsultarCatalogoUseCase {
    List<LibroResponse> obtenerDisponibles();
    List<LibroResponse> obtenerPorCategoria(String categoria);
    LibroResponse obtenerPorIsbn(String isbn);
}