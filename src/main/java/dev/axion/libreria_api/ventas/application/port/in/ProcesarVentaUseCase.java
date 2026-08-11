package dev.axion.libreria_api.ventas.application.port.in;

import dev.axion.libreria_api.ventas.application.dto.VentaRequest;
import dev.axion.libreria_api.ventas.domain.model.Venta;

public interface ProcesarVentaUseCase {
    Venta procesar(VentaRequest request);
}