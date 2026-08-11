package dev.axion.libreria_api.ventas.domain.port.out;
import dev.axion.libreria_api.ventas.domain.model.Venta;

public interface VentaRepositoryPort {
    Venta guardar(Venta venta);
}