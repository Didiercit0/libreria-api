package dev.axion.libreria_api.ventas.infrastructure.adapter.in.web;

import dev.axion.libreria_api.ventas.application.dto.VentaRequest;
import dev.axion.libreria_api.ventas.application.service.ProcesarVentaService;
import dev.axion.libreria_api.ventas.domain.model.Venta;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ventas")
public class VentaController {

    private final ProcesarVentaService ventaService;

    public VentaController(ProcesarVentaService ventaService) {
        this.ventaService = ventaService;
    }

    @PreAuthorize("hasAnyRole('EMPLEADO', 'ADMIN')")
    @PostMapping
    public ResponseEntity<Venta> realizarVenta(@RequestBody VentaRequest request) {
        Venta ticket = ventaService.procesar(request);
        return new ResponseEntity<>(ticket, HttpStatus.CREATED);
    }
}