package dev.axion.libreria_api.ventas.infrastructure.adapter.out.integration;

import dev.axion.libreria_api.catalogo.application.dto.LibroResponse;
import dev.axion.libreria_api.catalogo.application.port.in.ConsultarCatalogoUseCase;
import dev.axion.libreria_api.catalogo.application.port.in.GestionarLibroUseCase;
import dev.axion.libreria_api.ventas.domain.port.out.CatalogoIntegrationPort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CatalogoIntegrationAdapter implements CatalogoIntegrationPort {

    private final ConsultarCatalogoUseCase consultarCatalogo;
    private final GestionarLibroUseCase gestionarCatalogo;

    public CatalogoIntegrationAdapter(ConsultarCatalogoUseCase consultarCatalogo, GestionarLibroUseCase gestionarCatalogo) {
        this.consultarCatalogo = consultarCatalogo;
        this.gestionarCatalogo = gestionarCatalogo;
    }

    @Override
    public BigDecimal obtenerPrecioActual(String isbn) {
        LibroResponse libro = consultarCatalogo.obtenerPorIsbn(isbn);
        return libro.precio();
    }

    @Override
    public boolean validarDisponibilidad(String isbn, int cantidadRequerida) {
        try {
            LibroResponse libro = consultarCatalogo.obtenerPorIsbn(isbn);

            return libro.disponible() && cantidadRequerida == 1;
        } catch (RuntimeException e) {
            return false;
        }
    }

    @Override
    public void registrarSalidaInventario(String isbn, int cantidadVendida) {
        LibroResponse libro = consultarCatalogo.obtenerPorIsbn(isbn);
        gestionarCatalogo.darDeBaja(libro.id());
    }
}