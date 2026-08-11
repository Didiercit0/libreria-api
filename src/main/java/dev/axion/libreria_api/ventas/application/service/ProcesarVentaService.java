package dev.axion.libreria_api.ventas.application.service;

import dev.axion.libreria_api.ventas.application.dto.DetalleRequest;
import dev.axion.libreria_api.ventas.application.dto.VentaRequest;
import dev.axion.libreria_api.ventas.domain.model.DetalleVenta;
import dev.axion.libreria_api.ventas.domain.model.Venta;
import dev.axion.libreria_api.ventas.domain.port.out.CatalogoIntegrationPort;
import dev.axion.libreria_api.ventas.domain.port.out.VentaRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProcesarVentaService {

    private final VentaRepositoryPort ventaRepository;
    private final CatalogoIntegrationPort catalogoIntegration;

    public ProcesarVentaService(VentaRepositoryPort ventaRepository, CatalogoIntegrationPort catalogoIntegration) {
        this.ventaRepository = ventaRepository;
        this.catalogoIntegration = catalogoIntegration;
    }

    @Transactional
    public Venta procesar(VentaRequest request) {
        List<DetalleVenta> lineasTicket = new ArrayList<>();

        for (DetalleRequest item : request.items()) {
            if (!catalogoIntegration.validarDisponibilidad(item.isbn(), item.cantidad())) {
                throw new IllegalStateException("Stock insuficiente o libro no disponible: " + item.isbn());
            }

            BigDecimal precioCat = catalogoIntegration.obtenerPrecioActual(item.isbn());

            lineasTicket.add(new DetalleVenta(item.isbn(), item.cantidad(), precioCat));

            catalogoIntegration.registrarSalidaInventario(item.isbn(), item.cantidad());
        }

        Venta nuevaVenta = new Venta(null, request.usuarioId(), lineasTicket);

        return ventaRepository.guardar(nuevaVenta);
    }
}