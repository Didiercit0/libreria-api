package dev.axion.libreria_api.ventas.domain.port.out;

import java.math.BigDecimal;

public interface CatalogoIntegrationPort {
    BigDecimal obtenerPrecioActual(String isbn);
    boolean validarDisponibilidad(String isbn, int cantidadRequerida);
    void registrarSalidaInventario(String isbn, int cantidadVendida);
}