package dev.axion.libreria_api.reportes.infrastructure.adapter.in.web;

import dev.axion.libreria_api.reportes.application.port.in.GenerarReporteUseCase;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/reportes")
public class ReporteController {

    private final GenerarReporteUseCase generarReporteUseCase;

    public ReporteController(GenerarReporteUseCase generarReporteUseCase) {
        this.generarReporteUseCase = generarReporteUseCase;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/ventas/diario")
    public ResponseEntity<byte[]> descargarReporteVentas() {
        byte[] pdfBytes = generarReporteUseCase.generarReporteVentasDiario();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "Reporte_Ventas.pdf"); // Forza la descarga

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }
}